package com.sportmate.desktop.domain.usecase

import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryPolicy
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.repository.EventRepository

internal class GetEventHistoryUseCase(private val repository: EventRepository) {
    suspend operator fun invoke(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo> {
        if (!EventHistoryPolicy.isHistorical(filter.status)) {
            return NetworkResult.Failure(NetworkFailureEnum.INVALID_INPUT)
        }
        return repository.history(filter.copy(descending = true), page)
    }
}
