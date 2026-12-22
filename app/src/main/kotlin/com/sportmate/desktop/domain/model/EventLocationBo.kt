package com.sportmate.desktop.domain.model

import java.time.ZoneId

internal data class EventLocationBo(
    val municipalityName: String,
    val localityName: String,
    val zoneId: ZoneId,
)
