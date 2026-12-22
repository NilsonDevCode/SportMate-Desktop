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
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlinx.coroutines.test.runTest

class CredentialChangeSessionTest {
    private val now = Instant.parse("2030-01-01T00:00:00Z")
    private val session = AuthSessionBo("access", "refresh", "Bearer", now.plusSeconds(900), now.plusSeconds(3600))
    private val context = MunicipalContextBo(
        "demo-hall", 1L, "Demo", "Demo", MunicipalManagementScopeEnum.MUNICIPALITY, null, emptyList(),
    )
    private class Storage : SessionStorage {
        var value: AuthSessionBo? = null
        override suspend fun read() = value
        override suspend fun write(session: AuthSessionBo) { value = session }
        override suspend fun clear() { value = null }
    }

    private fun coordinator(storage: Storage) = MunicipalSessionCoordinator(
        storage,
        object : MunicipalSessionRepository {
            override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> = error("Unexpected refresh")
            override suspend fun context(token: String) = NetworkResult.Success(context)
            override suspend fun logout(token: String): Boolean = error("Unexpected remote logout")
        },
        Clock.fixed(now, ZoneOffset.UTC),
    )

    @Test
    fun successfulChangeClearsDurableSessionWithoutRemoteLogout() = runTest {
        val storage = Storage()
        val coordinator = coordinator(storage)
        coordinator.start(session)
        assertEquals(NetworkResult.Success(Unit), coordinator.changeCredentials { token ->
            assertEquals(session.accessToken, token)
            NetworkResult.Success(Unit)
        })
        assertNull(storage.value)
        assertEquals(NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED), coordinator.context())
    }

    @Test
    fun rejectedChangeRetainsValidSessionAndIsNotReplayed() = runTest {
        val storage = Storage()
        val coordinator = coordinator(storage)
        coordinator.start(session)
        val failure = NetworkResult.Failure(NetworkFailureEnum.INVALID_INPUT)
        var attempts = 0
        assertEquals(failure, coordinator.changeCredentials { attempts++; failure })
        assertEquals(1, attempts)
        assertEquals(session, storage.value)
        assertEquals(NetworkResult.Success(context), coordinator.context())
    }
}
