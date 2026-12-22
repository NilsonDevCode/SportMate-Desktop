package com.sportmate.desktop.domain.model

internal data class ParticipantPageBo(
    val items: List<ParticipantBo>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
