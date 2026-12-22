package com.sportmate.desktop.domain.model

import java.time.Instant

internal class MunicipalChallengeBo(
    val challengeToken: String,
    val expiresAt: Instant,
    val state: MunicipalAccessStateEnum,
)
