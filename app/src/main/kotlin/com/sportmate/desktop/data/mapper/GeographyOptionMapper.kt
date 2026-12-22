package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.GeographyOptionDto
import com.sportmate.desktop.domain.model.GeographyOptionBo

internal fun GeographyOptionDto.toBo(): GeographyOptionBo = GeographyOptionBo(id, code, name)
