package com.sportmate.desktop.domain.model

internal data class ParticipantDetailsPageBo(
    val items: List<ParticipantDetailsBo>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Long,
)
