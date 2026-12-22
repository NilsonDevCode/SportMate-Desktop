package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.AuthTokenResponseDto
import com.sportmate.desktop.domain.model.AuthSessionBo
import java.time.Instant

internal object AuthSessionMapper {
    fun map(dto: AuthTokenResponseDto): AuthSessionBo {
        require(dto.accessToken.isNotBlank() && dto.refreshToken.isNotBlank())
        require(dto.tokenType.equals("Bearer", ignoreCase = true))
        return AuthSessionBo(dto.accessToken, dto.refreshToken, dto.tokenType,
            Instant.parse(dto.accessTokenExpiresAt), Instant.parse(dto.refreshTokenExpiresAt))
    }
}
