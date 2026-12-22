package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.dto.RefreshTokenRequestDto
import com.sportmate.desktop.data.mapper.AuthSessionMapper
import com.sportmate.desktop.data.mapper.MunicipalContextMapper
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.data.remote.SessionApi
import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalMfaRepository
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository

private const val BEARER_PREFIX = "Bearer "

internal class MunicipalSessionRepositoryImpl(private val api: SessionApi, private val executor: NetworkExecutor, private val mfa: MunicipalMfaRepository) : MunicipalSessionRepository {
    override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> = map(executor.execute { api.refresh(RefreshTokenRequestDto(token)) }, AuthSessionMapper::map)
    override suspend fun context(token: String): NetworkResult<MunicipalContextBo> = map(executor.execute { api.context(BEARER_PREFIX + token) }, MunicipalContextMapper::map)
    override suspend fun logout(token: String): Boolean = mfa.logout(token)

    private fun <T, R> map(result: NetworkResult<T>, mapper: (T) -> R): NetworkResult<R> = when (result) {
        is NetworkResult.Failure -> result
        is NetworkResult.Success -> try { NetworkResult.Success(mapper(result.value)) }
        catch (_: IllegalArgumentException) { NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE) }
        catch (_: java.time.DateTimeException) { NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE) }
    }
}
