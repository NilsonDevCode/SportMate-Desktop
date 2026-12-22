package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class ParticipantPageDto(
    val items: List<ParticipantDto>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
