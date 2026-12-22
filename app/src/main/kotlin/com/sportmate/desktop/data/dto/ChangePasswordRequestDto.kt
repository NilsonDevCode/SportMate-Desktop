package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class ChangePasswordRequestDto(
    val currentPassword: String,
    val newPassword: String,
    val newPasswordConfirmation: String,
)
