package com.sportmate.desktop.domain.model

internal object MunicipalPasswordPolicy {
    private const val MIN_LENGTH = 8
    private const val MAX_UTF8_BYTES = 72

    fun accepts(password: String, confirmation: String): Boolean =
        password.length >= MIN_LENGTH && password.encodeToByteArray().size <= MAX_UTF8_BYTES && password == confirmation
}
