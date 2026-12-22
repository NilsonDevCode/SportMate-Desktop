package com.sportmate.desktop.ui.eventeditor

import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset

internal sealed interface EventEditorAction {
    data class TitleChanged(val value: String) : EventEditorAction
    data class DescriptionChanged(val value: String) : EventEditorAction
    data class MapsChanged(val value: String) : EventEditorAction
    data class CapacityChanged(val value: String) : EventEditorAction
    data class SportChanged(val value: Long) : EventEditorAction
    data class LocalityChanged(val value: Long) : EventEditorAction
    data class DateChanged(val value: LocalDate) : EventEditorAction
    data class TimeChanged(val value: LocalTime) : EventEditorAction
    data class ZoneChanged(val value: ZoneId) : EventEditorAction
    data class OffsetChanged(val value: ZoneOffset) : EventEditorAction
    data class EndDateChanged(val value: LocalDate) : EventEditorAction
    data class EndTimeChanged(val value: LocalTime) : EventEditorAction
    data class EndOffsetChanged(val value: ZoneOffset) : EventEditorAction
    data class ReasonChanged(val value: String) : EventEditorAction
    data object RequestSave : EventEditorAction
    data object ConfirmSave : EventEditorAction
    data object DismissSave : EventEditorAction
    data object ReloadConflict : EventEditorAction
    data object UseLatestVersion : EventEditorAction
}
