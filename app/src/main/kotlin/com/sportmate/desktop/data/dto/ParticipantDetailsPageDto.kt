package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class ParticipantDetailsPageDto(
    val items: List<ParticipantDetailsDto>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
