package com.sportmate.desktop.domain.model

internal data class EventPageBo(
    val events: List<EventBo>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
