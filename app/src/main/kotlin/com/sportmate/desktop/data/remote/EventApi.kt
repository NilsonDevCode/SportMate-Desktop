package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.dto.EventCancellationRequestDto
import com.sportmate.desktop.data.dto.EventDto
import com.sportmate.desktop.data.dto.EventPageDto
import com.sportmate.desktop.data.dto.EventRequestDto
import com.sportmate.desktop.data.dto.ParticipantPageDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

internal interface EventApi {
    @GET(EventNetworkConstant.EVENTS_PATH)
    suspend fun events(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Query(EventNetworkConstant.MUNICIPALITY_ID) municipalityId: Long?,
        @Query(EventNetworkConstant.LOCALITY_ID) localityId: Long?,
        @Query(EventNetworkConstant.SPORT_ID) sportId: Long?,
        @Query(EventNetworkConstant.ORGANIZER_TYPE) organizerType: String,
        @Query(EventNetworkConstant.CATEGORY) category: String?,
        @Query(EventNetworkConstant.FROM) from: String?,
        @Query(EventNetworkConstant.TO) to: String?,
        @Query(EventNetworkConstant.AVAILABLE_ONLY) availableOnly: Boolean?,
        @Query(EventNetworkConstant.TEXT) text: String?,
        @Query(EventNetworkConstant.PAGE) page: Int,
        @Query(EventNetworkConstant.SIZE) size: Int,
    ): Response<EventPageDto>

    @GET(EventNetworkConstant.MY_EVENTS_PATH)
    suspend fun myEvents(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Query(EventNetworkConstant.PAGE) page: Int,
        @Query(EventNetworkConstant.SIZE) size: Int,
    ): Response<EventPageDto>

    @GET(EventNetworkConstant.EVENT_DETAIL_PATH)
    suspend fun detail(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Path(EventNetworkConstant.EVENT_ID) eventId: String,
    ): Response<EventDto>

    @GET(EventNetworkConstant.PARTICIPANTS_PATH)
    suspend fun participants(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Path(EventNetworkConstant.EVENT_ID) eventId: String,
        @Query(EventNetworkConstant.PAGE) page: Int,
        @Query(EventNetworkConstant.SIZE) size: Int,
    ): Response<ParticipantPageDto>

    @POST(EventNetworkConstant.EVENTS_PATH)
    suspend fun create(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Body request: EventRequestDto,
    ): Response<EventDto>

    @PUT(EventNetworkConstant.EVENT_DETAIL_PATH)
    suspend fun update(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Path(EventNetworkConstant.EVENT_ID) eventId: String,
        @Query(EventNetworkConstant.REVISION) revision: Long,
        @Body request: EventRequestDto,
    ): Response<EventDto>

    @POST(EventNetworkConstant.CANCELLATION_PATH)
    suspend fun cancel(
        @Header(EventNetworkConstant.AUTHORIZATION) authorization: String,
        @Path(EventNetworkConstant.EVENT_ID) eventId: String,
        @Body request: EventCancellationRequestDto,
    ): Response<EventDto>
}
