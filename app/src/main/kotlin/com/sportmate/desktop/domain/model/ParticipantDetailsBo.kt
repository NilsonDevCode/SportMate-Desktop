package com.sportmate.desktop.domain.model

internal data class ParticipantDetailsBo(
    val registrationId: String,
    val firstName: String,
    val lastName: String,
    val municipalityName: String? = null,
    val localityName: String? = null,
    val status: RegistrationStatusEnum,
    val canExpel: Boolean,
)
