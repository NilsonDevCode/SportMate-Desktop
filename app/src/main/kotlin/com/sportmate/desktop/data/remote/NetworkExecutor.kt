package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.ApiErrorDto
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import java.io.IOException
import java.net.SocketTimeoutException
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import retrofit2.Response

internal class NetworkExecutor(private val json: Json) {
    suspend fun <T : Any> execute(request: suspend () -> Response<T>): NetworkResult<T> = try {
        val response = request()
        if (response.isSuccessful) {
            response.body()?.let { NetworkResult.Success(it) }
                ?: NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE, response.code())
        } else {
            failure(response)
        }
    } catch (error: CancellationException) {
        throw error
    } catch (_: SerializationException) {
        NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
    } catch (_: SocketTimeoutException) {
        NetworkResult.Failure(NetworkFailureEnum.TIMEOUT)
    } catch (_: IOException) {
        NetworkResult.Failure(NetworkFailureEnum.CONNECTION)
    }

    private fun failure(response: Response<*>): NetworkResult.Failure {
        val status = response.code()
        val error = response.errorBody()?.use { body ->
            try {
                json.decodeFromString<ApiErrorDto>(body.string())
            } catch (_: SerializationException) {
                null
            } catch (_: IOException) {
                null
            }
        }
        return NetworkResult.Failure(
            kind = classify(status),
            httpStatus = status,
            code = error?.code,
            invalidFields = error?.invalidFields.orEmpty(),
            retryAfter = response.headers()[HttpStatusConstant.RETRY_AFTER],
        )
    }

    private fun classify(status: Int): NetworkFailureEnum = when (status) {
        HttpStatusConstant.BAD_REQUEST -> NetworkFailureEnum.INVALID_INPUT
        HttpStatusConstant.UNAUTHORIZED -> NetworkFailureEnum.UNAUTHENTICATED
        HttpStatusConstant.FORBIDDEN -> NetworkFailureEnum.FORBIDDEN
        HttpStatusConstant.NOT_FOUND -> NetworkFailureEnum.NOT_FOUND
        HttpStatusConstant.CONFLICT -> NetworkFailureEnum.CONFLICT
        HttpStatusConstant.TOO_MANY_REQUESTS -> NetworkFailureEnum.THROTTLED
        in HttpStatusConstant.SERVER_ERRORS -> NetworkFailureEnum.SERVER
        else -> NetworkFailureEnum.UNKNOWN_HTTP
    }
}
