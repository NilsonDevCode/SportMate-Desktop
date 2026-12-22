package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.EventRepository

internal class ExpelEventParticipantUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(eventId: String, registrationId: String) =
        repository.expelParticipant(eventId, registrationId)
}
