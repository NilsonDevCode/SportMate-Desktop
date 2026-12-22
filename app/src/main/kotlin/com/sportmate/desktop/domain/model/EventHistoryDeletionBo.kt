package com.sportmate.desktop.domain.model

internal sealed interface EventHistoryDeletionBo {
    data class Single(val eventId: String) : EventHistoryDeletionBo
    data class Selection(val eventIds: Set<String>) : EventHistoryDeletionBo
    data class Clear(val scope: EventHistoryScopeEnum) : EventHistoryDeletionBo
}
