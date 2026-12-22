package com.sportmate.desktop.domain.model

import java.time.Instant

internal data class EventDraftCandidateBo(
    val sportId: Long?,
    val localityId: Long?,
    val title: String,
    val description: String,
    val mapsUrl: String,
    val capacity: Int?,
    val startsAt: Instant?,
    val endsAt: Instant?,
    val changeReason: String?,
)
