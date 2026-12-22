package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.repository.EventRepository

internal class GetEventDetailUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(eventId: String) =
        repository.detail(eventId)
}
