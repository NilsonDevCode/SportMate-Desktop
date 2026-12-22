package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.EventRepository

internal class CancelEventUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(eventId: String, reason: String) =
        repository.cancel(eventId, reason)
}
