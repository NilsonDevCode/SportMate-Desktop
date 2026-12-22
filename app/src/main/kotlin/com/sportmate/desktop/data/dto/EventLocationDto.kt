package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventLocationDto(
    val municipalityName: String,
    val localityName: String,
    val zoneId: String,
)
