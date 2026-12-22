package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.SportDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

internal interface SportApi {
    @GET(EventNetworkConstant.SPORTS_PATH)
    suspend fun sports(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
    ): Response<List<SportDto>>
}
