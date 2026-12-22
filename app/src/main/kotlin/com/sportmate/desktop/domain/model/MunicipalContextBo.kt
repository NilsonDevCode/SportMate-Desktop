package com.sportmate.desktop.domain.model

internal enum class MunicipalManagementScopeEnum { MUNICIPALITY, LOCALITY }

internal data class MunicipalLocalityBo(val id: Long, val name: String, val ineCode: String, val parentId: Long?, val kind: String)

internal data class MunicipalContextBo(
    val townHallId: String,
    val municipalityId: Long,
    val municipalityName: String,
    val provinceName: String,
    val managementScope: MunicipalManagementScopeEnum,
    val assignedLocalityId: Long?,
    val localities: List<MunicipalLocalityBo>,
) {
    val assignedLocality: MunicipalLocalityBo? get() = localities.firstOrNull { it.id == assignedLocalityId }
}
