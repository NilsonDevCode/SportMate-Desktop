package com.sportmate.desktop.domain.model

internal object EventMutationFailurePolicy {
    fun isUncertain(failure: NetworkResult.Failure): Boolean = failure.kind in setOf(
        NetworkFailureEnum.TIMEOUT,
        NetworkFailureEnum.CONNECTION,
        NetworkFailureEnum.SERVER,
        NetworkFailureEnum.INVALID_RESPONSE,
        NetworkFailureEnum.UNKNOWN_HTTP,
    )
}
