package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.MunicipalProfileBo
import com.sportmate.desktop.domain.model.NetworkResult

internal interface MunicipalProfileRepository {
    suspend fun profile(): NetworkResult<MunicipalProfileBo>
    suspend fun changePassword(current: String, password: String, confirmation: String): NetworkResult<Unit>
}
