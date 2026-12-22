package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class GetMyEventsUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(page: PageRequestBo = PageRequestBo()) =
        repository.myEvents(page)
}
