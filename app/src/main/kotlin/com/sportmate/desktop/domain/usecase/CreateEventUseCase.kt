package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class CreateEventUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(draft: EventDraftBo) =
        repository.create(draft)
}
