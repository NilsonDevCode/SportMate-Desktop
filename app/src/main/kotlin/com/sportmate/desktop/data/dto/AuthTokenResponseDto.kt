package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class AuthTokenResponseDto(val accessToken: String, val refreshToken: String, val tokenType: String, val accessTokenExpiresAt: String, val refreshTokenExpiresAt: String)
