package com.sportmate.desktop.domain.model

internal data class ParticipantBo(
    val registrationId: String,
    val userId: String,
    val firstName: String,
    val lastName: String,
    val status: RegistrationStatusEnum,
)
