package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class MunicipalPasswordRequestDto(
    val challengeToken: String,
    val newPassword: String,
    val newPasswordConfirmation: String,
)
