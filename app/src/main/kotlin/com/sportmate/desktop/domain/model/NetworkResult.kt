package com.sportmate.desktop.domain.model

internal sealed interface NetworkResult<out T> {
    data class Success<T>(val value: T) : NetworkResult<T>
    data class Failure(
        val kind: NetworkFailureEnum,
        val httpStatus: Int? = null,
        val code: String? = null,
        val invalidFields: List<String> = emptyList(),
        val retryAfter: String? = null,
    ) : NetworkResult<Nothing>
}
