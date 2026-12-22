package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.ParticipantDto
import com.sportmate.desktop.data.dto.ParticipantPageDto
import com.sportmate.desktop.domain.model.ParticipantBo
import com.sportmate.desktop.domain.model.ParticipantPageBo
import com.sportmate.desktop.domain.model.RegistrationStatusEnum

internal object ParticipantMapper {
    private fun map(dto: ParticipantDto) = ParticipantBo(
        registrationId = dto.registrationId,
        userId = dto.userId,
        firstName = dto.firstName,
        lastName = dto.lastName,
        status = RegistrationStatusEnum.valueOf(dto.status),
    )

    fun mapPage(dto: ParticipantPageDto) = ParticipantPageBo(
        items = dto.items.map(::map),
        page = dto.page,
        totalPages = dto.totalPages,
        totalElements = dto.totalElements,
    )
}
