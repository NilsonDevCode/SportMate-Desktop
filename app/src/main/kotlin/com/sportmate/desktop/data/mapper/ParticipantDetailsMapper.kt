package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.ParticipantDetailsDto
import com.sportmate.desktop.data.dto.ParticipantDetailsPageDto
import com.sportmate.desktop.domain.model.ParticipantDetailsBo
import com.sportmate.desktop.domain.model.ParticipantDetailsPageBo
import com.sportmate.desktop.domain.model.RegistrationStatusEnum

internal object ParticipantDetailsMapper {
    private fun map(dto: ParticipantDetailsDto) = ParticipantDetailsBo(
        registrationId = dto.registrationId,
        firstName = dto.firstName,
        lastName = dto.lastName,
        municipalityName = dto.municipalityName,
        localityName = dto.localityName,
        status = RegistrationStatusEnum.valueOf(dto.status),
        canExpel = dto.canExpel,
    )

    fun mapPage(dto: ParticipantDetailsPageDto) = ParticipantDetailsPageBo(
        items = dto.items.map(::map),
        page = dto.page,
        totalPages = dto.totalPages,
        totalElements = dto.totalElements,
    )
}
