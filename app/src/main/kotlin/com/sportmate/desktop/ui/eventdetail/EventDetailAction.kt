package com.sportmate.desktop.ui.eventdetail

internal sealed interface EventDetailAction {
    data object Refresh : EventDetailAction
    data object RetryParticipants : EventDetailAction
    data object PreviousPage : EventDetailAction
    data object NextPage : EventDetailAction
    data object RequestCancellation : EventDetailAction
    data class CancellationReasonChanged(val value: String) : EventDetailAction
    data object DismissCancellation : EventDetailAction
    data object ConfirmCancellation : EventDetailAction
    data class RequestExpulsion(val registrationId: String) : EventDetailAction
    data object DismissExpulsion : EventDetailAction
    data object ConfirmExpulsion : EventDetailAction
}
