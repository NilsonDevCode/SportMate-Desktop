package com.sportmate.desktop.ui.eventdetail

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.component.SportMateBadgeToneEnum
import com.sportmate.desktop.domain.model.RegistrationStatusEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_participant_cancelled
import com.sportmate.desktop.generated.resources.event_participant_confirmed
import com.sportmate.desktop.generated.resources.event_participant_pending
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun participantStatusLabel(status: RegistrationStatusEnum): String = stringResource(
    when (status) {
        RegistrationStatusEnum.CONFIRMED -> Res.string.event_participant_confirmed
        RegistrationStatusEnum.CANCELLED -> Res.string.event_participant_cancelled
        RegistrationStatusEnum.PENDING_RECONFIRMATION -> Res.string.event_participant_pending
    },
)

internal fun participantStatusTone(status: RegistrationStatusEnum): SportMateBadgeToneEnum = when (status) {
    RegistrationStatusEnum.CONFIRMED -> SportMateBadgeToneEnum.SUCCESS
    RegistrationStatusEnum.CANCELLED -> SportMateBadgeToneEnum.ERROR
    RegistrationStatusEnum.PENDING_RECONFIRMATION -> SportMateBadgeToneEnum.WARNING
}
