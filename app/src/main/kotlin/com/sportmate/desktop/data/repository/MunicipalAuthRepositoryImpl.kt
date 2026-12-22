package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.dto.MunicipalChallengeDto
import com.sportmate.desktop.data.dto.MunicipalLoginRequestDto
import com.sportmate.desktop.data.dto.MunicipalPasswordRequestDto
import com.sportmate.desktop.data.mapper.MunicipalChallengeMapper
import com.sportmate.desktop.data.remote.MunicipalAuthApi
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.domain.model.MunicipalChallengeBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalAuthRepository
import java.time.DateTimeException

internal class MunicipalAuthRepositoryImpl(
    private val api: MunicipalAuthApi,
    private val executor: NetworkExecutor,
) : MunicipalAuthRepository {
    override suspend fun login(email: String, password: String): NetworkResult<MunicipalChallengeBo> =
        map(executor.execute { api.login(MunicipalLoginRequestDto(email, password)) })

    override suspend fun changeInitialPassword(token: String, password: String, confirmation: String): NetworkResult<MunicipalChallengeBo> =
        map(executor.execute { api.changeInitialPassword(MunicipalPasswordRequestDto(token, password, confirmation)) })

    private fun map(result: NetworkResult<MunicipalChallengeDto>): NetworkResult<MunicipalChallengeBo> = when (result) {
        is NetworkResult.Failure -> result
        is NetworkResult.Success -> try {
            NetworkResult.Success(MunicipalChallengeMapper.map(result.value))
        } catch (_: IllegalArgumentException) {
            NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
        } catch (_: DateTimeException) {
            NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
        }
    }
}
