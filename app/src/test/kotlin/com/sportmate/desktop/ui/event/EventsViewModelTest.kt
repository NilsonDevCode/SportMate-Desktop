package com.sportmate.desktop.ui.event

import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventFilterBo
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
import com.sportmate.desktop.domain.model.ParticipantPageBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.model.SportCategoryEnum
import com.sportmate.desktop.domain.repository.EventRepository
import com.sportmate.desktop.domain.repository.SportRepository
import com.sportmate.desktop.domain.usecase.GetEventsUseCase
import com.sportmate.desktop.domain.usecase.GetSportsUseCase
import java.time.Instant
import java.time.ZoneId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class EventsViewModelTest {
    private val locality = MunicipalLocalityBo(11L, "Localidad demo", "demo-1", null, "DEMO")
    private val otherLocality = MunicipalLocalityBo(12L, "Otra localidad", "demo-2", null, "DEMO")
    private val municipalityContext = MunicipalContextBo(
        "demo-hall", 1L, "Municipio demo", "Provincia demo",
        MunicipalManagementScopeEnum.MUNICIPALITY, null, listOf(locality, otherLocality),
    )
    private val localContext = municipalityContext.copy(
        managementScope = MunicipalManagementScopeEnum.LOCALITY,
        assignedLocalityId = locality.id,
        localities = listOf(locality),
    )
    private val sport = SportBo(1L, "DEMO_SPORT", "Deporte demo", SportCategoryEnum.TEAM_SPORTS, "Equipo")

    private fun event(title: String = "Evento demo", townHallId: String = municipalityContext.townHallId) = EventBo(
        id = "demo-event", organizerType = EventOrganizerTypeEnum.MUNICIPAL,
        townHallId = townHallId, organizerName = "Organizador demo", sportId = sport.id,
        municipalityId = municipalityContext.municipalityId, localityId = locality.id,
        location = EventLocationBo("Municipio demo", locality.name, ZoneId.of("Europe/Madrid")),
        title = title, description = "Descripción demo", mapsUrl = "https://example.com/demo",
        capacity = 10, occupiedPlaces = 2L, availablePlaces = 8L,
        startsAt = Instant.parse("2030-01-20T16:00:00Z"), status = EventStatusEnum.PUBLISHED, revision = 0L,
    )

    private class EventsFake(
        var respond: suspend (EventFilterBo, PageRequestBo) -> NetworkResult<EventPageBo>,
    ) : EventRepository {
        val requests = mutableListOf<Pair<EventFilterBo, PageRequestBo>>()
        override suspend fun events(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> {
            requests.add(filter to page)
            return respond(filter, page)
        }
        override suspend fun myEvents(page: PageRequestBo): NetworkResult<EventPageBo> = error("Unexpected operation")
        override suspend fun detail(eventId: String): NetworkResult<EventBo> = error("Unexpected operation")
        override suspend fun participants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantPageBo> = error("Unexpected operation")
        override suspend fun create(draft: EventDraftBo): NetworkResult<EventBo> = error("Unexpected operation")
        override suspend fun update(eventId: String, revision: Long, draft: EventDraftBo): NetworkResult<EventBo> = error("Unexpected operation")
        override suspend fun cancel(eventId: String, reason: String): NetworkResult<EventBo> = error("Unexpected operation")
    }

    private inner class SportsFake : SportRepository {
        var requests = 0
        override suspend fun sports(): NetworkResult<List<SportBo>> {
            requests++
            return NetworkResult.Success(listOf(sport))
        }
    }

    @Test
    fun scopedSearchResetsPaginationWithoutEscapingAssignedLocality() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val events = EventsFake { _, page -> NetworkResult.Success(EventPageBo(listOf(event()), page.page, 3, 101L)) }
        val sports = SportsFake()
        val viewModel = EventsViewModel(localContext, GetEventsUseCase(events), GetSportsUseCase(sports))
        try {
            runCurrent()
            assertFalse(viewModel.uiState.value.canChooseLocality)
            assertEquals(locality.id, events.requests.single().first.localityId)
            viewModel.onAction(EventsAction.NextPage)
            runCurrent()
            assertEquals(1, viewModel.uiState.value.page?.page)
            viewModel.onAction(EventsAction.LocalityChanged(otherLocality.id))
            viewModel.onAction(EventsAction.SearchChanged("  carrera  "))
            viewModel.onAction(EventsAction.SportChanged(sport.id))
            assertEquals(2, events.requests.size)
            viewModel.onAction(EventsAction.ApplyFilters)
            runCurrent()
            val (filter, page) = events.requests.last()
            assertEquals(0, page.page)
            assertEquals("carrera", filter.text)
            assertEquals(sport.id, filter.sportId)
            assertEquals(locality.id, filter.localityId)
            assertEquals(municipalityContext.municipalityId, filter.municipalityId)
            assertEquals(1, viewModel.uiState.value.visibleEvents.size)
            viewModel.onAction(EventsAction.StatusChanged(EventStatusEnum.CANCELLED))
            assertTrue(viewModel.uiState.value.visibleEvents.isEmpty())
            assertEquals(101L, viewModel.uiState.value.page?.totalElements)
            assertEquals(3, events.requests.size)
            assertEquals(1, sports.requests)
        } finally {
            viewModel.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }

    @Test
    fun obsoleteSearchIsCancelledAndRetryUsesTheAppliedQuery() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        var cancelled = false
        var failNewQuery = true
        val events = EventsFake { filter, page ->
            when (filter.text) {
                "consulta lenta" -> try { awaitCancellation() } finally { cancelled = true }
                "consulta nueva" -> if (failNewQuery) {
                    NetworkResult.Failure(NetworkFailureEnum.CONNECTION)
                } else NetworkResult.Success(EventPageBo(listOf(event("Resultado nuevo")), page.page, 1, 1L))
                else -> NetworkResult.Success(EventPageBo(emptyList(), page.page, 0, 0L))
            }
        }
        val viewModel = EventsViewModel(municipalityContext, GetEventsUseCase(events), GetSportsUseCase(SportsFake()))
        try {
            runCurrent()
            viewModel.onAction(EventsAction.SearchChanged("consulta lenta"))
            viewModel.onAction(EventsAction.ApplyFilters)
            runCurrent()
            assertTrue(viewModel.uiState.value.isLoading)
            viewModel.onAction(EventsAction.SearchChanged("consulta nueva"))
            viewModel.onAction(EventsAction.ApplyFilters)
            runCurrent()
            assertTrue(cancelled)
            assertEquals(NetworkFailureEnum.CONNECTION, viewModel.uiState.value.failure?.kind)
            assertNull(viewModel.uiState.value.page)
            failNewQuery = false
            viewModel.onAction(EventsAction.Refresh)
            runCurrent()
            assertEquals("consulta nueva", events.requests.last().first.text)
            assertEquals("Resultado nuevo", viewModel.uiState.value.visibleEvents.single().title)
            assertFalse(viewModel.uiState.value.isLoading)
            assertNull(viewModel.uiState.value.failure)
        } finally {
            viewModel.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }

    @Test
    fun responseFromAnotherInstitutionIsRejectedInsteadOfBeingDisplayed() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val events = EventsFake { _, page ->
            NetworkResult.Success(EventPageBo(listOf(event(townHallId = "other-hall")), page.page, 1, 1L))
        }
        val viewModel = EventsViewModel(municipalityContext, GetEventsUseCase(events), GetSportsUseCase(SportsFake()))
        try {
            runCurrent()
            assertEquals(NetworkFailureEnum.INVALID_RESPONSE, assertNotNull(viewModel.uiState.value.failure).kind)
            assertNull(viewModel.uiState.value.page)
            assertTrue(viewModel.uiState.value.visibleEvents.isEmpty())
        } finally {
            viewModel.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }
}
