package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.MunicipalChallengeBo
import com.sportmate.desktop.domain.model.NetworkResult

internal interface MunicipalAuthRepository {
    suspend fun login(email: String, password: String): NetworkResult<MunicipalChallengeBo>
    suspend fun changeInitialPassword(token: String, password: String, confirmation: String): NetworkResult<MunicipalChallengeBo>
}
