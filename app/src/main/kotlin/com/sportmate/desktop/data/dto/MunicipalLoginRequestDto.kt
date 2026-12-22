package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class MunicipalLoginRequestDto(
    val email: String,
    val password: String,
)
