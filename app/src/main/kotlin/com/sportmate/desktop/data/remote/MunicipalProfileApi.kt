package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.ChangePasswordRequestDto
import com.sportmate.desktop.data.dto.MunicipalProfileDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

private const val PROFILE = "api/v1/users/me"
private const val CHANGE_PASSWORD = "$PROFILE/change-password"
private const val AUTHORIZATION = "Authorization"

internal interface MunicipalProfileApi {
    @GET(PROFILE)
    suspend fun profile(@Header(AUTHORIZATION) authorization: String): Response<MunicipalProfileDto>

    @POST(CHANGE_PASSWORD)
    suspend fun changePassword(
        @Header(AUTHORIZATION) authorization: String,
        @Body request: ChangePasswordRequestDto,
    ): Response<Void>
}
