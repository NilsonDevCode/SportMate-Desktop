package com.sportmate.desktop.domain.model

internal data class SportBo(
    val id: Long,
    val code: String,
    val name: String,
    val category: SportCategoryEnum,
    val categoryName: String,
)
