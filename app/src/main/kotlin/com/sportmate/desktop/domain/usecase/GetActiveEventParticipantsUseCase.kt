package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class GetActiveEventParticipantsUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(eventId: String, page: PageRequestBo = PageRequestBo()) =
        repository.activeParticipants(eventId, page)
}
