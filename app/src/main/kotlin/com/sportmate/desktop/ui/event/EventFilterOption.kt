package com.sportmate.desktop.ui.event

internal data class EventFilterOption<T>(
    val value: T,
    val label: String,
    val searchTerms: List<String> = listOf(label),
)
