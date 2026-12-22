package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.MunicipalChallengeDto
import com.sportmate.desktop.data.dto.MunicipalLoginRequestDto
import com.sportmate.desktop.data.dto.MunicipalPasswordRequestDto
import com.sportmate.desktop.data.dto.AuthTokenResponseDto
import com.sportmate.desktop.data.dto.MunicipalChallengeRequestDto
import com.sportmate.desktop.data.dto.MunicipalEnrollmentDto
import com.sportmate.desktop.data.dto.MunicipalTotpRequestDto
import com.sportmate.desktop.data.dto.RefreshTokenRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

private const val MUNICIPAL_LOGIN = "api/v1/auth/municipal/login"
private const val INITIAL_PASSWORD = "api/v1/auth/municipal/change-initial-password"

private const val MFA_ENROLLMENT = "api/v1/auth/municipal/mfa/enrollment"
private const val MFA_VERIFY = "api/v1/auth/municipal/mfa/verify"
private const val LOGOUT = "api/v1/auth/logout"

internal interface MunicipalAuthApi {
    @POST(MFA_ENROLLMENT)
    suspend fun enroll(@Body request: MunicipalChallengeRequestDto): Response<MunicipalEnrollmentDto>

    @POST(MFA_VERIFY)
    suspend fun verify(@Body request: MunicipalTotpRequestDto): Response<AuthTokenResponseDto>

    @POST(LOGOUT)
    suspend fun logout(@Body request: RefreshTokenRequestDto): Response<Unit>

    @POST(MUNICIPAL_LOGIN)
    suspend fun login(@Body request: MunicipalLoginRequestDto): Response<MunicipalChallengeDto>

    @POST(INITIAL_PASSWORD)
    suspend fun changeInitialPassword(@Body request: MunicipalPasswordRequestDto): Response<MunicipalChallengeDto>
}
