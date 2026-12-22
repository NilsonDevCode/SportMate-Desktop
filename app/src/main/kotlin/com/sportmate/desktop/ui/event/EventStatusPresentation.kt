package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMateBadgeToneEnum
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_status_cancelled
import com.sportmate.desktop.generated.resources.events_status_published
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun eventStatusLabel(status: EventStatusEnum): String = stringResource(
    when (status) {
        EventStatusEnum.PUBLISHED -> Res.string.events_status_published
        EventStatusEnum.CANCELLED -> Res.string.events_status_cancelled
    },
)

internal fun eventStatusTone(status: EventStatusEnum): SportMateBadgeToneEnum = when (status) {
    EventStatusEnum.PUBLISHED -> SportMateBadgeToneEnum.SUCCESS
    EventStatusEnum.CANCELLED -> SportMateBadgeToneEnum.ERROR
}
