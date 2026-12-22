package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventHistoryDeletionBo
import com.sportmate.desktop.domain.model.EventHistoryPolicy
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.repository.EventRepository

internal class DeleteEventHistoryUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(
        deletion: EventHistoryDeletionBo,
        context: MunicipalContextBo,
        visibleEvents: List<EventBo>,
    ): NetworkResult<Unit> {
        if (!EventHistoryPolicy.allowsDeletion(deletion, context, visibleEvents)) {
            return NetworkResult.Failure(NetworkFailureEnum.INVALID_INPUT)
        }
        return when (deletion) {
            is EventHistoryDeletionBo.Single -> repository.deleteHistoricalEvent(deletion.eventId)
            is EventHistoryDeletionBo.Selection -> repository.deleteHistoricalEvents(deletion.eventIds.toList())
            is EventHistoryDeletionBo.Clear -> repository.clearHistory(deletion.scope)
        }
    }
}
