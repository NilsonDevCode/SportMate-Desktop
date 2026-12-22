package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class UpdateEventUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(eventId: String, revision: Long, draft: EventDraftBo) =
        repository.update(eventId, revision, draft)
}
