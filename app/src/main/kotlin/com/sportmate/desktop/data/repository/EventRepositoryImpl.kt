package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.dto.EventBulkDeleteRequestDto
import com.sportmate.desktop.data.dto.EventCancellationRequestDto
import com.sportmate.desktop.data.dto.EventHistoryClearRequestDto
import com.sportmate.desktop.data.mapper.EventMapper
import com.sportmate.desktop.data.mapper.ParticipantMapper
import com.sportmate.desktop.data.mapper.ParticipantDetailsMapper
import com.sportmate.desktop.data.mapper.mapBody
import com.sportmate.desktop.data.remote.AuthenticatedRequestExecutor
import com.sportmate.desktop.data.remote.EventApi
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.domain.model.EventOrganizerTypeEnum
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.model.ParticipantPageBo
import com.sportmate.desktop.domain.model.ParticipantDetailsPageBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class EventRepositoryImpl(
    private val api: EventApi,
    private val requests: AuthenticatedRequestExecutor,
) : EventRepository {
    override suspend fun events(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> =
        requests.read { authorization ->
            api.events(
                authorization = authorization,
                municipalityId = filter.municipalityId,
                localityId = filter.localityId,
                sportId = filter.sportId,
                organizerType = EventOrganizerTypeEnum.MUNICIPAL.name,
                category = filter.category?.name,
                from = filter.from?.toString(),
                to = filter.to?.toString(),
                availableOnly = filter.availableOnly,
                text = filter.text,
                page = page.page,
                size = page.size,
                status = filter.status?.name,
                descending = filter.descending,
            )
        }.mapBody(EventMapper::mapPage)

    override suspend fun history(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> =
        requests.read { authorization ->
            api.history(
                authorization = authorization,
                municipalityId = filter.municipalityId,
                localityId = filter.localityId,
                sportId = filter.sportId,
                organizerType = EventOrganizerTypeEnum.MUNICIPAL.name,
                category = filter.category?.name,
                from = filter.from?.toString(),
                to = filter.to?.toString(),
                availableOnly = filter.availableOnly,
                text = filter.text,
                page = page.page,
                size = page.size,
                status = filter.status?.name,
                descending = filter.descending,
            )
        }.mapBody(EventMapper::mapPage)

    override suspend fun deleteHistoricalEvent(eventId: String): NetworkResult<Unit> =
        requests.writeNoContent { api.deleteHistoricalEvent(it, eventId) }

    override suspend fun deleteHistoricalEvents(eventIds: List<String>): NetworkResult<Unit> =
        requests.writeNoContent { api.deleteHistoricalEvents(it, EventBulkDeleteRequestDto(eventIds)) }

    override suspend fun clearHistory(scope: EventHistoryScopeEnum): NetworkResult<Unit> =
        requests.writeNoContent { api.clearHistory(it, EventHistoryClearRequestDto(scope.name)) }

    override suspend fun myEvents(page: PageRequestBo): NetworkResult<EventPageBo> =
        requests.read { api.myEvents(it, page.page, page.size) }.mapBody(EventMapper::mapPage)

    override suspend fun detail(eventId: String): NetworkResult<EventBo> =
        requests.read { api.detail(it, eventId) }.mapBody(EventMapper::map)

    override suspend fun participants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantPageBo> =
        requests.read { api.participants(it, eventId, page.page, page.size) }.mapBody(ParticipantMapper::mapPage)

    override suspend fun activeParticipants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantDetailsPageBo> =
        requests.read { api.activeParticipants(it, eventId, page.page, page.size) }.mapBody(ParticipantDetailsMapper::mapPage)

    override suspend fun expelParticipant(eventId: String, registrationId: String): NetworkResult<Unit> =
        requests.writeNoContent { api.expelParticipant(it, eventId, registrationId) }

    override suspend fun create(draft: EventDraftBo): NetworkResult<EventBo> =
        requests.write { api.create(it, EventMapper.toDto(draft)) }.mapBody(EventMapper::map)

    override suspend fun update(eventId: String, revision: Long, draft: EventDraftBo): NetworkResult<EventBo> =
        requests.write { api.update(it, eventId, revision, EventMapper.toDto(draft)) }.mapBody(EventMapper::map)

    override suspend fun cancel(eventId: String, reason: String): NetworkResult<EventBo> =
        requests.write { api.cancel(it, eventId, EventCancellationRequestDto(reason)) }.mapBody(EventMapper::map)
}
