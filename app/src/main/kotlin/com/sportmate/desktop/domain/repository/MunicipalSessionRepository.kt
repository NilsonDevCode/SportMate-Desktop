package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkResult

internal interface MunicipalSessionRepository {
    suspend fun refresh(token: String): NetworkResult<AuthSessionBo>
    suspend fun context(token: String): NetworkResult<MunicipalContextBo>
    suspend fun logout(token: String): Boolean
}
