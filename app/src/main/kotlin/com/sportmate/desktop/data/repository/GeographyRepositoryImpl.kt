package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.mapper.toBo
import com.sportmate.desktop.data.remote.GeographyApi
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.domain.model.GeographyOptionBo
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.GeographyRepository

internal class GeographyRepositoryImpl(
    private val api: GeographyApi,
    private val executor: NetworkExecutor,
) : GeographyRepository {
    override suspend fun countries(): NetworkResult<List<GeographyOptionBo>> =
        when (val result = executor.execute { api.countries() }) {
            is NetworkResult.Success -> NetworkResult.Success(result.value.map { it.toBo() })
            is NetworkResult.Failure -> result
        }
}
