package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventPageDto(
    val events: List<EventDto>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
