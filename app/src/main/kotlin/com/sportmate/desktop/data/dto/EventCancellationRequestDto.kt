package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class EventCancellationRequestDto(
    val reason: String,
)
