package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo

internal interface SportRepository {
    suspend fun sports(): NetworkResult<List<SportBo>>
}
