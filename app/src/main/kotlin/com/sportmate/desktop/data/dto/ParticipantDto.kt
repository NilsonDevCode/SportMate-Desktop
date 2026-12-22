package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class ParticipantDto(
    val registrationId: String,
    val userId: String,
    val firstName: String,
    val lastName: String,
    val status: String,
)
