package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.dto.ChangePasswordRequestDto
import com.sportmate.desktop.data.mapper.MunicipalProfileMapper
import com.sportmate.desktop.data.mapper.mapBody
import com.sportmate.desktop.data.remote.AuthenticatedRequestExecutor
import com.sportmate.desktop.data.remote.MunicipalProfileApi
import com.sportmate.desktop.domain.repository.MunicipalProfileRepository

internal class MunicipalProfileRepositoryImpl(
    private val api: MunicipalProfileApi,
    private val requests: AuthenticatedRequestExecutor,
) : MunicipalProfileRepository {
    override suspend fun profile() = requests.read(api::profile).mapBody(MunicipalProfileMapper::map)

    override suspend fun changePassword(current: String, password: String, confirmation: String) =
        requests.changeCredentials { authorization ->
            api.changePassword(authorization, ChangePasswordRequestDto(current, password, confirmation))
        }
}
