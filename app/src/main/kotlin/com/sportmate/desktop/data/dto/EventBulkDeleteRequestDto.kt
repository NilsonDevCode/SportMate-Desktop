package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventBulkDeleteRequestDto(
    val eventIds: List<String>,
)
