package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import java.time.Clock
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

private const val REFRESH_MARGIN_SECONDS = 30L

internal class MunicipalSessionCoordinator(
    private val storage: SessionStorage,
    private val repository: MunicipalSessionRepository,
    private val clock: Clock = Clock.systemUTC(),
) {
    private val mutex = Mutex()
    private var session: AuthSessionBo? = null

    suspend fun restore(): NetworkResult<MunicipalContextBo> = guarded {
        session = storage.read()
        contextLocked()
    }

    suspend fun start(value: AuthSessionBo): NetworkResult<MunicipalContextBo> = guarded {
        clearLocked()
        storage.write(value)
        session = value
        contextLocked()
    }

    suspend fun context(): NetworkResult<MunicipalContextBo> = guarded { contextLocked() }

    suspend fun <T> readAuthenticated(
        operation: suspend (String) -> NetworkResult<T>,
    ): NetworkResult<T> = guarded {
        executeLocked(retryUnauthorized = true, operation = operation)
    }

    suspend fun <T> writeAuthenticated(
        operation: suspend (String) -> NetworkResult<T>,
    ): NetworkResult<T> = guarded {
        executeLocked(retryUnauthorized = false, operation = operation)
    }

    suspend fun changeCredentials(
        operation: suspend (String) -> NetworkResult<Unit>,
    ): NetworkResult<Unit> = guarded {
        // Complete the non-idempotent request and remove revoked local credentials together.
        currentCoroutineContext().ensureActive()
        withContext(NonCancellable) {
            val result = executeLocked(retryUnauthorized = false, operation = operation)
            if (result is NetworkResult.Success) clearLocked()
            result
        }
    }

    private suspend fun contextLocked(): NetworkResult<MunicipalContextBo> =
        executeLocked(
            retryUnauthorized = true,
            invalidateForbidden = true,
            operation = repository::context,
        )

    private suspend fun ensureActiveLocked(): NetworkResult.Failure? {
        val current = session ?: return invalid()
        val now = clock.instant()
        if (!current.refreshTokenExpiresAt.isAfter(now)) {
            clearLocked()
            return invalid()
        }
        return if (!current.accessTokenExpiresAt.isAfter(now.plusSeconds(REFRESH_MARGIN_SECONDS))) {
            rotateLocked(current)
        } else null
    }

    private suspend fun <T> executeLocked(
        retryUnauthorized: Boolean,
        invalidateForbidden: Boolean = false,
        operation: suspend (String) -> NetworkResult<T>,
    ): NetworkResult<T> {
        ensureActiveLocked()?.let { return it }
        currentCoroutineContext().ensureActive()
        val active = session ?: return invalid()
        var result = operation(active.accessToken)
        if (retryUnauthorized && result is NetworkResult.Failure && result.kind == NetworkFailureEnum.UNAUTHENTICATED) {
            rotateLocked(active)?.let { return it }
            currentCoroutineContext().ensureActive()
            result = operation(requireNotNull(session).accessToken)
        }
        return finishLocked(result, invalidateForbidden)
    }

    private suspend fun <T> finishLocked(
        result: NetworkResult<T>,
        invalidateForbidden: Boolean,
    ): NetworkResult<T> {
        if (result is NetworkResult.Failure &&
            (result.kind == NetworkFailureEnum.UNAUTHENTICATED ||
                (invalidateForbidden && result.kind == NetworkFailureEnum.FORBIDDEN))
        ) {
            clearLocked()
        }
        return result
    }

    private suspend fun rotateLocked(current: AuthSessionBo): NetworkResult.Failure? =
        withContext(NonCancellable) {
            // A cancelled screen must not interrupt refresh-token rotation or persistence.
            // The previous durable token is removed before the non-idempotent request.
            clearLocked()
            when (val result = repository.refresh(current.refreshToken)) {
                is NetworkResult.Failure -> invalid()
                is NetworkResult.Success -> {
                    storage.write(result.value)
                    session = result.value
                    null
                }
            }
        }

    private fun invalid() = NetworkResult.Failure(NetworkFailureEnum.UNAUTHENTICATED)

    private suspend fun clearLocked() = withContext(NonCancellable) {
        session = null
        storage.clear()
    }

    suspend fun logout(): Boolean = mutex.withLock {
        try {
            val current = session ?: storage.read()
            clearLocked()
            current == null || repository.logout(current.refreshToken)
        } catch (error: CancellationException) {
            throw error
        } catch (_: Exception) {
            false
        }
    }

    private suspend fun <T> guarded(operation: suspend () -> NetworkResult<T>): NetworkResult<T> = mutex.withLock {
        try {
            operation()
        } catch (error: CancellationException) {
            throw error
        } catch (_: Exception) {
            // Fail closed; cleanup can itself fail if the storage is unavailable.
            try {
                clearLocked()
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                session = null
            }
            NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
        }
    }
}
