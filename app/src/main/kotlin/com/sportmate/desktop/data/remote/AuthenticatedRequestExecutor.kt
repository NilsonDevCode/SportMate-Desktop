package com.sportmate.desktop.data.remote

import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.MunicipalSessionCoordinator
import retrofit2.Response

private const val BEARER_PREFIX = "Bearer "

internal class AuthenticatedRequestExecutor(
    private val coordinator: MunicipalSessionCoordinator,
    private val executor: NetworkExecutor,
) {
    suspend fun <T : Any> read(
        request: suspend (String) -> Response<T>,
    ): NetworkResult<T> =
        coordinator.readAuthenticated { token ->
            executor.execute { request(BEARER_PREFIX + token) }
        }

    suspend fun <T : Any> write(
        request: suspend (String) -> Response<T>,
    ): NetworkResult<T> =
        coordinator.writeAuthenticated { token ->
            executor.execute { request(BEARER_PREFIX + token) }
        }

    suspend fun writeNoContent(
        request: suspend (String) -> Response<Void>,
    ): NetworkResult<Unit> =
        coordinator.writeAuthenticated { token ->
            executor.executeNoContent { request(BEARER_PREFIX + token) }
        }

    suspend fun changeCredentials(
        request: suspend (String) -> Response<Void>,
    ): NetworkResult<Unit> =
        coordinator.changeCredentials { token ->
            executor.executeNoContent { request(BEARER_PREFIX + token) }
        }
}