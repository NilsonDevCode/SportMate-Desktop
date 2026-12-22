package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class MunicipalProfileDto(
    val firstName: String,
    val lastName: String,
    val email: String,
    val role: String,
)
