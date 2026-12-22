package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalEventScope
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import java.time.Clock
import java.time.Instant

private const val UPCOMING_LIMIT = 5

internal class GetUpcomingMunicipalEventsUseCase(
    private val getEvents: GetEventsUseCase,
    private val clock: Clock = Clock.systemUTC(),
) {
    suspend operator fun invoke(context: MunicipalContextBo): NetworkResult<List<EventBo>> {
        val now = clock.instant()
        val filter = createFilter(context, now) ?: return invalidResponse()
        val upcoming = linkedMapOf<String, EventBo>()
        var index = PageConstant.FIRST_PAGE
        var totalPages: Int
        do {
            val result = getEvents(filter, PageRequestBo(page = index))
            val page = when (result) {
                is NetworkResult.Failure -> return result
                is NetworkResult.Success -> result.value
            }
            if (!isAllowedPage(page, index, context)) return invalidResponse()
            totalPages = page.totalPages
            collectUpcoming(page, now, upcoming)
            index++
        } while (index < totalPages && upcoming.size < UPCOMING_LIMIT)
        return NetworkResult.Success(upcoming.values.sortedBy { it.startsAt }.take(UPCOMING_LIMIT))
    }

    private fun createFilter(context: MunicipalContextBo, now: Instant): EventFilterBo? {
        val locality = context.assignedLocalityId
        if (context.managementScope == MunicipalManagementScopeEnum.LOCALITY &&
            (locality == null || !MunicipalEventScope.allowsLocality(context, locality))) return null
        return EventFilterBo(
            municipalityId = context.municipalityId,
            localityId = locality.takeIf { context.managementScope == MunicipalManagementScopeEnum.LOCALITY },
            from = now,
            status = EventStatusEnum.PUBLISHED,
            descending = false,
        )
    }

    private fun isAllowedPage(page: EventPageBo, index: Int, context: MunicipalContextBo): Boolean =
        page.page == index && page.totalPages >= PageConstant.FIRST_PAGE &&
            page.totalElements >= page.events.size.toLong() &&
            page.events.all { MunicipalEventScope.allowsEvent(context, it) }

    private fun collectUpcoming(page: EventPageBo, now: Instant, upcoming: MutableMap<String, EventBo>) {
        page.events.filter { it.status == EventStatusEnum.PUBLISHED && it.startsAt.isAfter(now) }
            .forEach { upcoming.putIfAbsent(it.id, it) }
    }

    private fun invalidResponse() = NetworkResult.Failure(NetworkFailureEnum.INVALID_RESPONSE)
}
