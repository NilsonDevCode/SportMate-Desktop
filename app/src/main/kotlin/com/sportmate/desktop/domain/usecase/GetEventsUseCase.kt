package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class GetEventsUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(filter: EventFilterBo = EventFilterBo(), page: PageRequestBo = PageRequestBo()) =
        repository.events(filter, page)
}
