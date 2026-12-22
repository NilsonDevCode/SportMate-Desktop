package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.MunicipalContextDto
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalLocalityBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum

internal object MunicipalContextMapper {
    fun map(dto: MunicipalContextDto): MunicipalContextBo {
        require(dto.townHall.active)
        val scope = MunicipalManagementScopeEnum.valueOf(dto.managementScope)
        val localities = dto.localities.map { MunicipalLocalityBo(it.id, it.name, it.ineCode, it.parentId, it.kind) }
        if (scope == MunicipalManagementScopeEnum.LOCALITY) {
            require(dto.assignedLocalityId != null && localities.size == 1 && localities.single().id == dto.assignedLocalityId)
        }
        return MunicipalContextBo(dto.townHall.id, dto.townHall.municipalityId, dto.townHall.municipalityName, dto.townHall.provinceName, scope, dto.assignedLocalityId, localities)
    }
}
