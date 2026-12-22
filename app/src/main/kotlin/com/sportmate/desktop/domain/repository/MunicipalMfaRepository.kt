package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.NetworkResult

internal interface MunicipalMfaRepository {
    suspend fun enroll(token: String): NetworkResult<String>
    suspend fun verify(token: String, code: String): NetworkResult<AuthSessionBo>
    suspend fun logout(refreshToken: String): Boolean
}
