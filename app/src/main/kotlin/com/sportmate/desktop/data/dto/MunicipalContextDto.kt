package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class TownHallDto(val id: String, val municipalityId: Long, val municipalityCode: String, val municipalityName: String, val provinceId: Long, val provinceName: String, val active: Boolean)

@Serializable
internal data class MunicipalLocalityDto(val id: Long, val name: String, val ineCode: String, val parentId: Long? = null, val kind: String)

@Serializable
internal data class MunicipalContextDto(val townHall: TownHallDto, val managementScope: String, val assignedLocalityId: Long? = null, val localities: List<MunicipalLocalityDto>)
