package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.MunicipalProfileDto
import com.sportmate.desktop.domain.model.MunicipalProfileBo

private const val MUNICIPAL_ROLE = "MUNICIPAL_ADMIN"

internal object MunicipalProfileMapper {
    fun map(dto: MunicipalProfileDto): MunicipalProfileBo {
        require(dto.role == MUNICIPAL_ROLE && dto.email.isNotBlank())
        return MunicipalProfileBo(dto.firstName, dto.lastName, dto.email)
    }
}
