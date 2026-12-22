package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import java.time.Clock
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

private const val REFRESH_MARGIN_SECONDS = 30L

internal class MunicipalSessionCoordinator(private val storage: SessionStorage, private val repository: MunicipalSessionRepository, private val clock: Clock = Clock.systemUTC()) {
    private val mutex = Mutex()
    private var session: AuthSessionBo? = null
    private fun invalid() = NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED)

    suspend fun restore(): NetworkResult<MunicipalContextBo> = guarded {
        session = storage.read()
        if (session == null) invalid() else contextLocked()
    }

    suspend fun start(value: AuthSessionBo): NetworkResult<MunicipalContextBo> = guarded {
        storage.clear()
        storage.write(value)
        session = value
        contextLocked()
    }

    suspend fun context(): NetworkResult<MunicipalContextBo> = guarded { contextLocked() }

    private suspend fun contextLocked(): NetworkResult<MunicipalContextBo> {
        val current = session ?: return invalid()
        if (!current.refreshTokenExpiresAt.isAfter(clock.instant())) { clearLocked(); return invalid() }
        if (!current.accessTokenExpiresAt.isAfter(clock.instant().plusSeconds(REFRESH_MARGIN_SECONDS))) {
            val failure = rotateLocked(current)
            if (failure != null) return failure
        }
        val active = session ?: return invalid()
        var result = repository.context(active.accessToken)
        if (result is NetworkResult.Failure && result.kind == NetworkFailureEnum.UNAUTHENTICATED) {
            val failure = rotateLocked(active)
            if (failure != null) return failure
            result = repository.context(requireNotNull(session).accessToken)
        }
        if (result is NetworkResult.Failure && result.kind in setOf(NetworkFailureEnum.UNAUTHENTICATED, NetworkFailureEnum.FORBIDDEN)) clearLocked()
        return result
    }

    private suspend fun rotateLocked(current: AuthSessionBo): NetworkResult.Failure? {
        // Remove the previous durable token before sending a non-idempotent rotation.
        clearLocked()
        return when (val result = repository.refresh(current.refreshToken)) {
            is NetworkResult.Failure -> invalid() // uncertain rotation must never replay the old token
            is NetworkResult.Success -> {
                storage.write(result.value)
                session = result.value
                null
            }
        }
    }

    private suspend fun clearLocked() { session = null; storage.clear() }

    suspend fun logout(): Boolean = mutex.withLock {
        try {
            val current = session ?: storage.read()
            clearLocked()
            current == null || repository.logout(current.refreshToken)
        } catch (error: CancellationException) { throw error }
        catch (_: Exception) { false }
    }

    private suspend fun guarded(operation: suspend () -> NetworkResult<MunicipalContextBo>): NetworkResult<MunicipalContextBo> = mutex.withLock {
        try { operation() }
        catch (error: CancellationException) { throw error }
        catch (_: Exception) { session = null; NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE) }
    }
}
