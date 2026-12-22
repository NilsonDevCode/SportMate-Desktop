package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class GeographyOptionDto(
    val id: Long,
    val code: String,
    val name: String,
)
