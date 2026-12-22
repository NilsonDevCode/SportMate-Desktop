package com.sportmate.desktop.ui.event

import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.domain.model.EventStatusEnum
import java.time.ZoneId

internal sealed interface EventsAction {
    data class SearchChanged(val text: String) : EventsAction
    data class SportChanged(val sportId: Long?) : EventsAction
    data class LocalityChanged(val localityId: Long?) : EventsAction
    data class StatusChanged(val status: EventStatusEnum?) : EventsAction
    data object ApplyFilters : EventsAction
    data object ResetFilters : EventsAction
    data object Refresh : EventsAction
    data object RetrySports : EventsAction
    data object PreviousPage : EventsAction
    data object NextPage : EventsAction
    data class HistoryFromChanged(val text: String) : EventsAction
    data class HistoryToChanged(val text: String) : EventsAction
    data class HistoryZoneChanged(val zone: ZoneId) : EventsAction
    data class ToggleHistorySelection(val eventId: String) : EventsAction
    data class RequestHistoryDelete(val eventId: String) : EventsAction
    data class RequestHistoryClear(val scope: EventHistoryScopeEnum) : EventsAction
    data object RequestSelectedHistoryDeletion : EventsAction
    data object ConfirmHistoryDeletion : EventsAction
    data object DismissHistoryDeletion : EventsAction
    data object AcknowledgeUncertainCreation : EventsAction
}
