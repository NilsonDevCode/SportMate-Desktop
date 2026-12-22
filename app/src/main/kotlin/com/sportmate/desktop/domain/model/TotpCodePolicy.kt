package com.sportmate.desktop.domain.model

internal object TotpCodePolicy {
    const val LENGTH = 6
    fun accepts(code: String): Boolean = code.length == LENGTH && code.all { it in '0'..'9' }
}
