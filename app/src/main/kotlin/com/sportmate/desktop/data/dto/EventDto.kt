package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventDto(
    val id: String,
    val organizerType: String,
    val organizerUserId: String? = null,
    val townHallId: String? = null,
    val organizerName: String,
    val sportId: Long,
    val municipalityId: Long,
    val localityId: Long,
    val location: EventLocationDto,
    val title: String,
    val description: String,
    val mapsUrl: String,
    val capacity: Int,
    val occupiedPlaces: Long,
    val availablePlaces: Long,
    val startsAt: String,
    val endsAt: String,
    val status: String,
    val revision: Long,
    val cancellationReason: String? = null,
)
