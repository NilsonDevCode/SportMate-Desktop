package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.MunicipalChallengeDto
import com.sportmate.desktop.domain.model.MunicipalAccessStateEnum
import com.sportmate.desktop.domain.model.MunicipalChallengeBo
import java.time.Instant

internal object MunicipalChallengeMapper {
    fun map(dto: MunicipalChallengeDto): MunicipalChallengeBo = MunicipalChallengeBo(
        challengeToken = dto.challengeToken,
        expiresAt = Instant.parse(dto.expiresAt),
        state = MunicipalAccessStateEnum.valueOf(dto.state),
    )
}
