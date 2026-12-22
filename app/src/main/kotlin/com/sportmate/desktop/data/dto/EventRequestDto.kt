package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventRequestDto(
    val sportId: Long,
    val municipalityId: Long,
    val localityId: Long,
    val title: String,
    val description: String,
    val mapsUrl: String,
    val capacity: Int,
    val startsAt: String,
    val endsAt: String,
    val changeReason: String? = null,
)
