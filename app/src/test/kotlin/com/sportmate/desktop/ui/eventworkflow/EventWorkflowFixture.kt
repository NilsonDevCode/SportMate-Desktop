package com.sportmate.desktop.ui.eventworkflow

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.domain.model.ParticipantDetailsBo
import com.sportmate.desktop.domain.model.ParticipantDetailsPageBo
import com.sportmate.desktop.domain.model.EventLocationBo
import com.sportmate.desktop.domain.model.EventOrganizerTypeEnum
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalLocalityBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.model.ParticipantBo
import com.sportmate.desktop.domain.model.ParticipantPageBo
import com.sportmate.desktop.domain.model.RegistrationStatusEnum
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.model.SportCategoryEnum
import com.sportmate.desktop.domain.repository.EventRepository
import java.time.Instant
import java.time.ZoneId

internal object EventWorkflowFixture {
    val now: Instant = Instant.parse("2030-01-01T00:00:00Z")
    val zone: ZoneId = ZoneId.of("Europe/Madrid")
    val locality = MunicipalLocalityBo(11L, "Localidad A", "demo-a", null, "DEMO")
    val otherLocality = MunicipalLocalityBo(12L, "Localidad B", "demo-b", null, "DEMO")
    val context = MunicipalContextBo(
        "hall-a", 1L, "Municipio A", "Provincia A", MunicipalManagementScopeEnum.MUNICIPALITY,
        null, listOf(locality, otherLocality),
    )
    val localContext = context.copy(
        managementScope = MunicipalManagementScopeEnum.LOCALITY,
        assignedLocalityId = locality.id,
        localities = listOf(locality),
    )
    val sport = SportBo(1L, "DEMO", "Deporte demo", SportCategoryEnum.TEAM_SPORTS, "Equipo")
    val sports = listOf(sport)
    const val MAPS_URL = "https://www.google.com/maps/search/?api=1&query=Demo"
    val existing = EventBo(
        id = "event-a", organizerType = EventOrganizerTypeEnum.MUNICIPAL, townHallId = context.townHallId,
        organizerName = "Municipio A", sportId = sport.id, municipalityId = context.municipalityId,
        localityId = locality.id, location = EventLocationBo(context.municipalityName, locality.name, zone),
        title = "Evento original", description = "Descripción de prueba", mapsUrl = MAPS_URL,
        capacity = 10, occupiedPlaces = 2L, availablePlaces = 8L,
        startsAt = Instant.parse("2030-01-20T16:00:00Z"), endsAt = Instant.parse("2030-01-20T19:00:00Z"), status = EventStatusEnum.PUBLISHED, revision = 4L,
    )
    val participant = ParticipantBo("registration-a", "citizen-a", "Nombre", "Apellido", RegistrationStatusEnum.CONFIRMED)
}

internal class EventWorkflowRepository(var current: EventBo = EventWorkflowFixture.existing) : EventRepository {
    var creations = 0
    var cancellations = 0
    var expulsions = 0
    var expelled = false
    var expulsionAllowed = true
    var expulsionFailure: NetworkResult.Failure? = null
    var reads = 0
    val participantRequests = mutableListOf<Int>()
    val revisions = mutableListOf<Long>()
    var nextCreateFailure: NetworkResult.Failure? = null
    var nextCancelFailure: NetworkResult.Failure? = null
    var lastDraft: EventDraftBo? = null
    var lastReason: String? = null

    override suspend fun events(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> =
        NetworkResult.Success(EventPageBo(listOf(current), page.page, 1, 1L))

    override suspend fun history(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> =
        NetworkResult.Success(EventPageBo(listOf(current).filter { it.status == filter.status }, page.page, 1,
            if (current.status == filter.status) 1L else 0L))
    override suspend fun deleteHistoricalEvent(eventId: String): NetworkResult<Unit> = error("Unexpected operation")
    override suspend fun deleteHistoricalEvents(eventIds: List<String>): NetworkResult<Unit> = error("Unexpected operation")
    override suspend fun clearHistory(scope: EventHistoryScopeEnum): NetworkResult<Unit> = error("Unexpected operation")
    override suspend fun myEvents(page: PageRequestBo): NetworkResult<EventPageBo> =
        events(EventFilterBo(), page)

    override suspend fun detail(eventId: String): NetworkResult<EventBo> {
        reads++
        return NetworkResult.Success(current)
    }

    override suspend fun participants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantPageBo> {
        participantRequests.add(page.page)
        val status = if (current.status == EventStatusEnum.CANCELLED) RegistrationStatusEnum.CANCELLED else RegistrationStatusEnum.CONFIRMED
        return NetworkResult.Success(ParticipantPageBo(listOf(EventWorkflowFixture.participant.copy(status = status)), page.page, 2, 2L))
    }

    override suspend fun activeParticipants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantDetailsPageBo> {
        participantRequests.add(page.page)
        val items = if (current.status == EventStatusEnum.CANCELLED || expelled) emptyList() else listOf(ParticipantDetailsBo(
            registrationId = EventWorkflowFixture.participant.registrationId,
            firstName = EventWorkflowFixture.participant.firstName,
            lastName = EventWorkflowFixture.participant.lastName,
            municipalityName = EventWorkflowFixture.context.municipalityName,
            localityName = EventWorkflowFixture.locality.name,
            status = RegistrationStatusEnum.CONFIRMED,
            canExpel = expulsionAllowed,
        ))
        return NetworkResult.Success(ParticipantDetailsPageBo(items, page.page,
            if (items.isEmpty()) 0 else 2, if (items.isEmpty()) 0L else 2L))
    }

    override suspend fun expelParticipant(eventId: String, registrationId: String): NetworkResult<Unit> {
        expulsions++
        check(eventId == current.id && registrationId == EventWorkflowFixture.participant.registrationId)
        expulsionFailure?.let { return it }
        expelled = true
        current = current.copy(occupiedPlaces = current.occupiedPlaces.dec(), availablePlaces = current.availablePlaces.inc())
        return NetworkResult.Success(Unit)
    }

    override suspend fun create(draft: EventDraftBo): NetworkResult<EventBo> {
        creations++
        lastDraft = draft
        nextCreateFailure?.let { return it }
        current = fromDraft(draft).copy(revision = 0L, occupiedPlaces = 0L, availablePlaces = draft.capacity.toLong())
        return NetworkResult.Success(current)
    }

    override suspend fun update(eventId: String, revision: Long, draft: EventDraftBo): NetworkResult<EventBo> {
        revisions.add(revision)
        lastDraft = draft
        if (revision != current.revision) return NetworkResult.Failure(NetworkFailureEnum.CONFLICT, 409)
        current = fromDraft(draft).copy(revision = current.revision.inc())
        return NetworkResult.Success(current)
    }

    override suspend fun cancel(eventId: String, reason: String): NetworkResult<EventBo> {
        cancellations++
        lastReason = reason
        current = current.copy(status = EventStatusEnum.CANCELLED, cancellationReason = reason,
            occupiedPlaces = 0L, availablePlaces = current.capacity.toLong())
        nextCancelFailure?.let { return it }
        return NetworkResult.Success(current)
    }

    private fun fromDraft(draft: EventDraftBo): EventBo = current.copy(
        sportId = draft.sportId, municipalityId = draft.municipalityId, localityId = draft.localityId,
        title = draft.title, description = draft.description, mapsUrl = draft.mapsUrl,
        capacity = draft.capacity, startsAt = draft.startsAt, endsAt = draft.endsAt,
    )
}
