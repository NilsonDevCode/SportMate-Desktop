package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class ParticipantDetailsDto(
    val registrationId: String,
    val firstName: String,
    val lastName: String,
    val municipalityName: String? = null,
    val localityName: String? = null,
    val status: String,
    val canExpel: Boolean,
)
