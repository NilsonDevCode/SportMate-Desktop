package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class MunicipalChallengeDto(
    val challengeToken: String,
    val expiresAt: String,
    val state: String,
)
