package com.sportmate.desktop.domain.model

import java.time.Instant

internal data class EventBo(
    val id: String,
    val organizerType: EventOrganizerTypeEnum,
    val organizerUserId: String? = null,
    val townHallId: String? = null,
    val organizerName: String,
    val sportId: Long,
    val municipalityId: Long,
    val localityId: Long,
    val location: EventLocationBo,
    val title: String,
    val description: String,
    val mapsUrl: String,
    val capacity: Int,
    val occupiedPlaces: Long,
    val availablePlaces: Long,
    val startsAt: Instant,
    val endsAt: Instant,
    val status: EventStatusEnum,
    val revision: Long,
    val cancellationReason: String? = null,
)
