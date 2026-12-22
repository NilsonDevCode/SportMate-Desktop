package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.dto.MunicipalChallengeRequestDto
import com.sportmate.desktop.data.dto.MunicipalTotpRequestDto
import com.sportmate.desktop.data.dto.RefreshTokenRequestDto
import com.sportmate.desktop.data.mapper.AuthSessionMapper
import com.sportmate.desktop.data.remote.MunicipalAuthApi
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.MunicipalMfaRepository
import java.io.IOException
import java.time.DateTimeException
import kotlinx.coroutines.CancellationException

internal class MunicipalMfaRepositoryImpl(
    private val api: MunicipalAuthApi,
    private val executor: NetworkExecutor,
) : MunicipalMfaRepository {
    override suspend fun enroll(token: String): NetworkResult<String> =
        when (val result = executor.execute { api.enroll(MunicipalChallengeRequestDto(token)) }) {
            is NetworkResult.Failure -> result
            is NetworkResult.Success -> if (result.value.otpAuthUri.startsWith("otpauth://totp/")) {
                NetworkResult.Success(result.value.otpAuthUri)
            } else NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
        }

    override suspend fun verify(token: String, code: String): NetworkResult<AuthSessionBo> =
        when (val result = executor.execute { api.verify(MunicipalTotpRequestDto(token, code)) }) {
            is NetworkResult.Failure -> result
            is NetworkResult.Success -> try {
                NetworkResult.Success(AuthSessionMapper.map(result.value))
            } catch (_: IllegalArgumentException) {
                NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
            } catch (_: DateTimeException) {
                NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
            }
        }

    override suspend fun logout(refreshToken: String): Boolean = try {
        api.logout(RefreshTokenRequestDto(refreshToken)).isSuccessful
    } catch (exception: CancellationException) {
        throw exception
    } catch (_: IOException) {
        false
    } catch (_: RuntimeException) {
        false
    }
}
