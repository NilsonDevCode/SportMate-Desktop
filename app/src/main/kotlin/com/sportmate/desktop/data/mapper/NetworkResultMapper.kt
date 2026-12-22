package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import java.time.DateTimeException

internal fun <T, R> NetworkResult<T>.mapBody(mapper: (T) -> R): NetworkResult<R> = when (this) {
    is NetworkResult.Failure -> this
    is NetworkResult.Success -> try {
        NetworkResult.Success(mapper(value))
    } catch (_: IllegalArgumentException) {
        NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
    } catch (_: DateTimeException) {
        NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
    }
}
