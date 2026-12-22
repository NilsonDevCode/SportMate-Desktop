package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.EventDto
import com.sportmate.desktop.data.dto.EventLocationDto
import com.sportmate.desktop.data.dto.EventPageDto
import com.sportmate.desktop.data.dto.EventRequestDto
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventLocationBo
import com.sportmate.desktop.domain.model.EventOrganizerTypeEnum
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import java.time.Instant
import java.time.ZoneId

internal object EventMapper {
    fun map(dto: EventDto) = EventBo(
        id = dto.id,
        organizerType = EventOrganizerTypeEnum.valueOf(dto.organizerType),
        organizerUserId = dto.organizerUserId,
        townHallId = dto.townHallId,
        organizerName = dto.organizerName,
        sportId = dto.sportId,
        municipalityId = dto.municipalityId,
        localityId = dto.localityId,
        location = mapLocation(dto.location),
        title = dto.title,
        description = dto.description,
        mapsUrl = dto.mapsUrl,
        capacity = dto.capacity,
        occupiedPlaces = dto.occupiedPlaces,
        availablePlaces = dto.availablePlaces,
        startsAt = Instant.parse(dto.startsAt),
        endsAt = Instant.parse(dto.endsAt),
        status = EventStatusEnum.valueOf(dto.status),
        revision = dto.revision,
        cancellationReason = dto.cancellationReason,
    )

    fun mapPage(dto: EventPageDto) = EventPageBo(
        events = dto.events.map(::map),
        page = dto.page,
        totalPages = dto.totalPages,
        totalElements = dto.totalElements,
    )

    fun toDto(draft: EventDraftBo) = EventRequestDto(
        sportId = draft.sportId,
        municipalityId = draft.municipalityId,
        localityId = draft.localityId,
        title = draft.title,
        description = draft.description,
        mapsUrl = draft.mapsUrl,
        capacity = draft.capacity,
        startsAt = draft.startsAt.toString(),
        endsAt = draft.endsAt.toString(),
        changeReason = draft.changeReason,
    )

    private fun mapLocation(dto: EventLocationDto) = EventLocationBo(
        municipalityName = dto.municipalityName,
        localityName = dto.localityName,
        zoneId = ZoneId.of(dto.zoneId),
    )
}
