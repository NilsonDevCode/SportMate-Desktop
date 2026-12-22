package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.GeographyOptionBo
import com.sportmate.desktop.domain.model.NetworkResult

internal interface GeographyRepository {
    suspend fun countries(): NetworkResult<List<GeographyOptionBo>>
}
