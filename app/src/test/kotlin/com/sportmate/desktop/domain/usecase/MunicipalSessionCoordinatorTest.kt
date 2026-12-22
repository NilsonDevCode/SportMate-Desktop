package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.*
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import kotlinx.coroutines.async
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class MunicipalSessionCoordinatorTest {
    private val now = Instant.parse("2030-01-01T00:00:00Z")
    private fun session(expires: Instant) = AuthSessionBo("access", "refresh", "Bearer", expires, now.plusSeconds(3600))
    private val context = MunicipalContextBo("hall", 1, "Demo", "Demo", MunicipalManagementScopeEnum.MUNICIPALITY, null, emptyList())
    private inner class Storage(var value: AuthSessionBo?) : SessionStorage {
        override suspend fun read() = value
        override suspend fun write(session: AuthSessionBo) { value = session }
        override suspend fun clear() { value = null }
    }
    private inner class Remote : MunicipalSessionRepository {
        var rotations = 0
        var fail = false
        override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> {
            rotations++
            return if (fail) NetworkResult.Failure(NetworkFailureEnum.TIMEOUT) else NetworkResult.Success(session(now.plusSeconds(900)))
        }
        override suspend fun context(token: String) = NetworkResult.Success(context)
        override suspend fun logout(token: String) = true
    }
    @Test fun concurrentRestoreAndContextRotateOnce() = runTest {
        val storage = Storage(session(now))
        val remote = Remote()
        val coordinator = MunicipalSessionCoordinator(storage, remote, Clock.fixed(now, ZoneOffset.UTC))
        assertIs<NetworkResult.Success<MunicipalContextBo>>(coordinator.restore())
        val first = async { coordinator.context() }
        val second = async { coordinator.context() }
        first.await(); second.await()
        assertEquals(1, remote.rotations)
    }
    @Test fun uncertainRefreshIsNotReplayed() = runTest {
        val storage = Storage(session(now))
        val remote = Remote().apply { fail = true }
        val coordinator = MunicipalSessionCoordinator(storage, remote, Clock.fixed(now, ZoneOffset.UTC))
        assertIs<NetworkResult.Failure>(coordinator.restore())
        assertIs<NetworkResult.Failure>(coordinator.context())
        assertNull(storage.value)
        assertEquals(1, remote.rotations)
    }
    @Test fun logoutClearsStorage() = runTest {
        val storage = Storage(session(now.plusSeconds(900)))
        val coordinator = MunicipalSessionCoordinator(storage, Remote(), Clock.fixed(now, ZoneOffset.UTC))
        coordinator.restore()
        assertEquals(true, coordinator.logout())
        assertNull(storage.value)
    }
}
