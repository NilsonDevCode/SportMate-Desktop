package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.mapper.SportMapper
import com.sportmate.desktop.data.mapper.mapBody
import com.sportmate.desktop.data.remote.AuthenticatedRequestExecutor
import com.sportmate.desktop.data.remote.SportApi
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.repository.SportRepository

internal class SportRepositoryImpl(
    private val api: SportApi,
    private val requests: AuthenticatedRequestExecutor,
) : SportRepository {
    override suspend fun sports(): NetworkResult<List<SportBo>> =
        requests.read(api::sports).mapBody { sports -> sports.map(SportMapper::map) }
}
