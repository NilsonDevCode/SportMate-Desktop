package com.sportmate.desktop.domain.model

import java.time.Instant

internal data class EventFilterBo(
    val municipalityId: Long? = null,
    val localityId: Long? = null,
    val sportId: Long? = null,
    val category: SportCategoryEnum? = null,
    val from: Instant? = null,
    val to: Instant? = null,
    val availableOnly: Boolean? = null,
    val text: String? = null,
    val status: EventStatusEnum? = null,
    val descending: Boolean? = null,
)
