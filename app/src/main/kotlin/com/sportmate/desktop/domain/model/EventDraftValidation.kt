package com.sportmate.desktop.domain.model

internal sealed interface EventDraftValidation {
    data class Valid(val draft: EventDraftBo) : EventDraftValidation
    data class Invalid(val issues: Set<EventDraftIssueEnum>) : EventDraftValidation
}
