package com.sportmate.desktop.domain.model

internal enum class NetworkFailureEnum {
    INVALID_INPUT, UNAUTHENTICATED, FORBIDDEN, NOT_FOUND, CONFLICT,
    THROTTLED, SERVER, TIMEOUT, CONNECTION, INVALID_RESPONSE, UNKNOWN_HTTP
}
