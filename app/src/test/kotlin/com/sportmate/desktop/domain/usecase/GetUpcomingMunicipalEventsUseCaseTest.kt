package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.repository.EventRepository
import com.sportmate.desktop.ui.eventworkflow.EventWorkflowFixture
import com.sportmate.desktop.ui.eventworkflow.EventWorkflowRepository
import java.time.Clock
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.runBlocking

internal class GetUpcomingMunicipalEventsUseCaseTest {
    private val fixture = EventWorkflowFixture
    private val clock = Clock.fixed(fixture.now, ZoneOffset.UTC)

    @Test
    fun skipsCancelledAndPastEventsAcrossPages() = runBlocking {
        val cancelled = fixture.existing.copy(id = "cancelled", status = EventStatusEnum.CANCELLED)
        val past = fixture.existing.copy(id = "past", startsAt = fixture.now.minusSeconds(1))
        val repository = PagesRepository(listOf(listOf(past, cancelled), listOf(fixture.existing)))
        val result = useCase(repository)(fixture.context)
        assertEquals(listOf(fixture.existing), assertIs<NetworkResult.Success<List<EventBo>>>(result).value)
        assertEquals(listOf(0, 1), repository.requests.map { it.page })
        assertEquals(fixture.now, repository.filters.first().from)
    }

    @Test
    fun limitsPreviewAndStopsPaging() = runBlocking {
        val upcoming = List(6) { index -> fixture.existing.copy(id = "event-$index", startsAt = fixture.existing.startsAt.plusSeconds(index.toLong())) }
        val repository = PagesRepository(listOf(upcoming, listOf(fixture.existing)))
        val result = useCase(repository)(fixture.context)
        assertEquals(upcoming.take(5), assertIs<NetworkResult.Success<List<EventBo>>>(result).value)
        assertEquals(listOf(0), repository.requests.map { it.page })
    }

    @Test
    fun restrictsLocalityAndRejectsForeignEvent() = runBlocking {
        val foreign = fixture.existing.copy(localityId = fixture.otherLocality.id)
        val repository = PagesRepository(listOf(listOf(foreign)))
        val result = useCase(repository)(fixture.localContext)
        assertEquals(NetworkFailureEnum.INVALID_RESPONSE, assertIs<NetworkResult.Failure>(result).kind)
        assertEquals(fixture.locality.id, repository.filters.single().localityId)
    }

    @Test
    fun propagatesNetworkFailure() = runBlocking {
        val failure = NetworkResult.Failure(NetworkFailureEnum.CONNECTION)
        val repository = PagesRepository(emptyList(), failure)
        assertEquals(failure, useCase(repository)(fixture.context))
    }

    @Test
    fun returnsEmptyWhenNoEventsExist() = runBlocking {
        val result = useCase(PagesRepository(emptyList()))(fixture.context)
        assertEquals(emptyList<EventBo>(), assertIs<NetworkResult.Success<List<EventBo>>>(result).value)
    }

    private fun useCase(repository: EventRepository) = GetUpcomingMunicipalEventsUseCase(GetEventsUseCase(repository), clock)

    private class PagesRepository(
        private val pages: List<List<EventBo>>,
        private val failure: NetworkResult.Failure? = null,
    ) : EventRepository by EventWorkflowRepository() {
        val requests = mutableListOf<PageRequestBo>()
        val filters = mutableListOf<EventFilterBo>()

        override suspend fun events(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> {
            requests.add(page)
            filters.add(filter)
            return failure ?: NetworkResult.Success(EventPageBo(
                pages.getOrElse(page.page) { emptyList() }, page.page, pages.size, pages.sumOf { it.size }.toLong(),
            ))
        }
    }
}
