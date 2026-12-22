package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import java.time.Clock
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest

class SessionRefreshCancellationTest {
    private val now = Instant.parse("2030-01-01T00:00:00Z")
    private val context = MunicipalContextBo(
        "demo-hall", 1L, "Demo", "Demo", MunicipalManagementScopeEnum.MUNICIPALITY, null, emptyList(),
    )
    private fun session(access: String, refresh: String, expiresIn: Long) =
        AuthSessionBo(access, refresh, "Bearer", now.plusSeconds(expiresIn), now.plusSeconds(3600))

    private class Storage : SessionStorage {
        var value: AuthSessionBo? = null
        override suspend fun read() = value
        override suspend fun write(session: AuthSessionBo) { value = session }
        override suspend fun clear() { value = null }
    }

    private class MutableClock(var current: Instant) : Clock() {
        override fun instant() = current
        override fun getZone(): ZoneId = ZoneOffset.UTC
        override fun withZone(zone: ZoneId): Clock = Clock.fixed(current, zone)
    }

    @Test
    fun cancellingAnObsoleteSearchDoesNotInterruptRefreshRotationOrReplayItsRead() = runTest {
        val refreshStarted = CompletableDeferred<Unit>()
        val releaseRefresh = CompletableDeferred<Unit>()
        val storage = Storage()
        val clock = MutableClock(now)
        var rotations = 0
        val remote = object : MunicipalSessionRepository {
            override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> {
                rotations++
                assertEquals("old-refresh", token)
                refreshStarted.complete(Unit)
                releaseRefresh.await()
                return NetworkResult.Success(session("new-access", "new-refresh", 1800))
            }
            override suspend fun context(token: String) = NetworkResult.Success(context)
            override suspend fun logout(token: String) = true
        }
        val coordinator = MunicipalSessionCoordinator(storage, remote, clock)
        assertIs<NetworkResult.Success<MunicipalContextBo>>(coordinator.start(session("old-access", "old-refresh", 900)))
        clock.current = now.plusSeconds(890)
        var obsoleteCalls = 0
        val request = launch {
            coordinator.readAuthenticated { token ->
                obsoleteCalls++
                NetworkResult.Success(token)
            }
        }
        try {
            refreshStarted.await()
            request.cancel()
        } finally {
            releaseRefresh.complete(Unit)
        }
        request.join()
        assertEquals(0, obsoleteCalls)
        assertEquals("new-refresh", storage.value?.refreshToken)
        assertEquals(NetworkResult.Success("new-access"), coordinator.readAuthenticated { NetworkResult.Success(it) })
        assertEquals(1, rotations)
    }
}
