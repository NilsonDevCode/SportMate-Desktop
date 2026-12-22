package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMateBadgeToneEnum
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_status_cancelled
import com.sportmate.desktop.generated.resources.events_status_published
import com.sportmate.desktop.generated.resources.events_status_in_progress
import com.sportmate.desktop.generated.resources.events_status_completed
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun eventStatusLabel(status: EventStatusEnum): String = stringResource(
    when (status) {
        EventStatusEnum.PUBLISHED -> Res.string.events_status_published
        EventStatusEnum.IN_PROGRESS -> Res.string.events_status_in_progress
        EventStatusEnum.COMPLETED -> Res.string.events_status_completed
        EventStatusEnum.CANCELLED -> Res.string.events_status_cancelled
    },
)

internal fun eventStatusTone(status: EventStatusEnum): SportMateBadgeToneEnum = when (status) {
    EventStatusEnum.PUBLISHED -> SportMateBadgeToneEnum.SUCCESS
    EventStatusEnum.IN_PROGRESS -> SportMateBadgeToneEnum.WARNING
    EventStatusEnum.COMPLETED -> SportMateBadgeToneEnum.SUCCESS
    EventStatusEnum.CANCELLED -> SportMateBadgeToneEnum.ERROR
}
