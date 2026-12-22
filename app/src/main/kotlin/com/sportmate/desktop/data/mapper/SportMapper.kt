package com.sportmate.desktop.data.mapper

import com.sportmate.desktop.data.dto.SportDto
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.model.SportCategoryEnum

internal object SportMapper {
    fun map(dto: SportDto) = SportBo(
        id = dto.id,
        code = dto.code,
        name = dto.name,
        category = SportCategoryEnum.valueOf(dto.category),
        categoryName = dto.categoryName,
    )
}
