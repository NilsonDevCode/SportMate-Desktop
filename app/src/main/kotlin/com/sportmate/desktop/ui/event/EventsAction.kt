package com.sportmate.desktop.ui.event

import com.sportmate.desktop.domain.model.EventStatusEnum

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
    data object AcknowledgeUncertainCreation : EventsAction
}
