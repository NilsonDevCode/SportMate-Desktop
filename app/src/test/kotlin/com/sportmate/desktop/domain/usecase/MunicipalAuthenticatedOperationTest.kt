package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import java.time.Clock
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.test.runTest

class MunicipalAuthenticatedOperationTest {
    private val now = Instant.parse("2030-01-01T00:00:00Z")
    private val municipalContext = MunicipalContextBo(
        "demo-hall", 1L, "Demo", "Demo", MunicipalManagementScopeEnum.MUNICIPALITY, null, emptyList(),
    )

    private fun session(access: String, refresh: String, expiresAt: Instant = now.plusSeconds(900)) =
        AuthSessionBo(access, refresh, "Bearer", expiresAt, now.plusSeconds(3600))

    private class Storage(var value: AuthSessionBo? = null) : SessionStorage {
        override suspend fun read() = value
        override suspend fun write(session: AuthSessionBo) { value = session }
        override suspend fun clear() { value = null }
    }

    private inner class Remote : MunicipalSessionRepository {
        val refreshTokens = mutableListOf<String>()
        var failRefresh = false
        override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> {
            refreshTokens.add(token)
            return if (failRefresh) NetworkResult.Failure(NetworkFailureEnum.TIMEOUT)
            else NetworkResult.Success(session("new-access", "new-refresh", now.plusSeconds(1800)))
        }
        override suspend fun context(token: String) = NetworkResult.Success(municipalContext)
        override suspend fun logout(token: String) = true
    }

    private class MutableClock(var current: Instant) : Clock() {
        override fun instant() = current
        override fun getZone(): ZoneId = ZoneOffset.UTC
        override fun withZone(zone: ZoneId): Clock = Clock.fixed(current, zone)
    }

    private inner class Fixture {
        val storage = Storage()
        val remote = Remote()
        val clock = MutableClock(now)
        val coordinator = MunicipalSessionCoordinator(storage, remote, clock)
        suspend fun start() {
            assertIs<NetworkResult.Success<MunicipalContextBo>>(coordinator.start(session("old-access", "old-refresh")))
        }
    }

    @Test
    fun noSessionPreventsAuthenticatedRequest() = runTest {
        val fixture = Fixture()
        var calls = 0
        val result = fixture.coordinator.readAuthenticated {
            calls++
            NetworkResult.Success(Unit)
        }
        assertEquals(NetworkFailureEnum.UNAUTHENTICATED, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(0, calls)
    }

    @Test
    fun writeRefreshesExpiringTokenBeforeSendingExactlyOnce() = runTest {
        val fixture = Fixture()
        fixture.start()
        fixture.clock.current = now.plusSeconds(880)
        val sent = mutableListOf<String>()
        val result = fixture.coordinator.writeAuthenticated { token ->
            sent.add(token)
            NetworkResult.Success(Unit)
        }
        assertIs<NetworkResult.Success<Unit>>(result)
        assertEquals(listOf("new-access"), sent)
        assertEquals(listOf("old-refresh"), fixture.remote.refreshTokens)
        assertEquals("new-refresh", fixture.storage.value?.refreshToken)
    }

    @Test
    fun concurrentReadsRetryUnauthorizedWithOneRotation() = runTest {
        val fixture = Fixture()
        fixture.start()
        val sent = mutableListOf<String>()
        suspend fun read() = fixture.coordinator.readAuthenticated { token ->
            sent.add(token)
            if (token == "old-access") NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED)
            else NetworkResult.Success(token)
        }
        val first = async { read() }
        val second = async { read() }
        assertEquals(NetworkResult.Success("new-access"), first.await())
        assertEquals(NetworkResult.Success("new-access"), second.await())
        assertEquals(listOf("old-access", "new-access", "new-access"), sent)
        assertEquals(listOf("old-refresh"), fixture.remote.refreshTokens)
    }

    @Test
    fun readForbiddenDoesNotDestroyValidSession() = runTest {
        val fixture = Fixture()
        fixture.start()
        val result = fixture.coordinator.readAuthenticated<Unit> { NetworkResult.Failure(NetworkFailureEnum.FORBIDDEN) }
        assertEquals(NetworkFailureEnum.FORBIDDEN, assertIs<NetworkResult.Failure>(result).kind)
        assertNotNull(fixture.storage.value)
        assertEquals(NetworkResult.Success("old-access"), fixture.coordinator.readAuthenticated { NetworkResult.Success(it) })
        assertEquals(emptyList(), fixture.remote.refreshTokens)
    }

    @Test
    fun secondUnauthorizedReadClearsSessionWithoutFurtherRotation() = runTest {
        val fixture = Fixture()
        fixture.start()
        var calls = 0
        val result = fixture.coordinator.readAuthenticated<Unit> {
            calls++
            NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED)
        }
        assertEquals(NetworkFailureEnum.UNAUTHENTICATED, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(2, calls)
        assertEquals(listOf("old-refresh"), fixture.remote.refreshTokens)
        assertNull(fixture.storage.value)
    }

    @Test
    fun unauthorizedWriteIsNeverReplayed() = runTest {
        val fixture = Fixture()
        fixture.start()
        var calls = 0
        val result = fixture.coordinator.writeAuthenticated<Unit> {
            calls++
            NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED)
        }
        assertEquals(NetworkFailureEnum.UNAUTHENTICATED, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(1, calls)
        assertEquals(emptyList(), fixture.remote.refreshTokens)
        assertNull(fixture.storage.value)
    }

    @Test
    fun timedOutWriteIsNeverReplayed() = runTest {
        val fixture = Fixture()
        fixture.start()
        var calls = 0
        val result = fixture.coordinator.writeAuthenticated<Unit> {
            calls++
            NetworkResult.Failure(NetworkFailureEnum.TIMEOUT)
        }
        assertEquals(NetworkFailureEnum.TIMEOUT, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(1, calls)
        assertNotNull(fixture.storage.value)
    }

    @Test
    fun failedRotationStopsWriteAndDiscardsOldToken() = runTest {
        val fixture = Fixture()
        fixture.start()
        fixture.clock.current = now.plusSeconds(880)
        fixture.remote.failRefresh = true
        var calls = 0
        val result = fixture.coordinator.writeAuthenticated {
            calls++
            NetworkResult.Success(Unit)
        }
        assertEquals(NetworkFailureEnum.UNAUTHENTICATED, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(0, calls)
        assertNull(fixture.storage.value)
        assertEquals(listOf("old-refresh"), fixture.remote.refreshTokens)
    }

    @Test
    fun cancellationPropagatesWithoutReplayingOperation() = runTest {
        val fixture = Fixture()
        fixture.start()
        var calls = 0
        assertFailsWith<CancellationException> {
            fixture.coordinator.writeAuthenticated<Unit> {
                calls++
                throw CancellationException()
            }
        }
        assertEquals(1, calls)
        assertNotNull(fixture.storage.value)
    }
}
