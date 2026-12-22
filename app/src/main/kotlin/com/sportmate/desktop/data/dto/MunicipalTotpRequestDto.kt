package com.sportmate.desktop.data.dto

import kotlinx.serialization.Serializable

@Serializable
internal class MunicipalTotpRequestDto(val challengeToken: String, val code: String)
