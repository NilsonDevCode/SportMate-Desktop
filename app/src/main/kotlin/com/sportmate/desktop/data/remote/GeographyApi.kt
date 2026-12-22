package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.GeographyOptionDto
import retrofit2.Response
import retrofit2.http.GET

internal interface GeographyApi {
    @GET(NetworkConstant.COUNTRIES_PATH)
    suspend fun countries(): Response<List<GeographyOptionDto>>
}
