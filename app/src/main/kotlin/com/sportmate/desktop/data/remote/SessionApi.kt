package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.AuthTokenResponseDto
import com.sportmate.desktop.data.dto.MunicipalContextDto
import com.sportmate.desktop.data.dto.RefreshTokenRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

private const val REFRESH = "api/v1/auth/refresh"
private const val CONTEXT = "api/v1/town-halls/me"
private const val AUTHORIZATION = "Authorization"

internal interface SessionApi {
    @POST(REFRESH)
    suspend fun refresh(@Body request: RefreshTokenRequestDto): Response<AuthTokenResponseDto>

    @GET(CONTEXT)
    suspend fun context(@Header(AUTHORIZATION) authorization: String): Response<MunicipalContextDto>
}
