package com.sportmate.desktop.domain.model

import java.time.Instant

internal class AuthSessionBo(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String,
    val accessTokenExpiresAt: Instant,
    val refreshTokenExpiresAt: Instant,
)
