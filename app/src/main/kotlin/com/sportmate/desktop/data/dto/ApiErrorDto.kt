package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal data class ApiErrorDto(
    val status: Int,
    val code: String,
    val message: String,
    val invalidFields: List<String>,
)
