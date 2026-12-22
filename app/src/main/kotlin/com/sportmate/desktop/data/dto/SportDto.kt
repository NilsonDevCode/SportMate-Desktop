package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class SportDto(
    val id: Long,
    val code: String,
    val name: String,
    val category: String,
    val categoryName: String,
)
