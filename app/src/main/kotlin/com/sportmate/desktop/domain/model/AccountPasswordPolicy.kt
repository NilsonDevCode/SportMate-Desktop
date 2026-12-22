package com.sportmate.desktop.domain.model

private const val MAX_UTF8_BYTES = 72

internal object AccountPasswordPolicy {
    fun accepts(current: String, password: String, confirmation: String): Boolean =
        current.isNotEmpty() && current.encodeToByteArray().size <= MAX_UTF8_BYTES &&
            current != password && MunicipalPasswordPolicy.accepts(password, confirmation)
}
