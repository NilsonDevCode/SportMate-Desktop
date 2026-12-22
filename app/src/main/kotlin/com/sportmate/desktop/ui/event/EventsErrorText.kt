package com.sportmate.desktop.ui.event

import androidx.compose.runtime.Composable
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_error_conflict
import com.sportmate.desktop.generated.resources.events_error_connection
import com.sportmate.desktop.generated.resources.events_error_forbidden
import com.sportmate.desktop.generated.resources.events_error_input
import com.sportmate.desktop.generated.resources.events_error_not_found
import com.sportmate.desktop.generated.resources.events_error_response
import com.sportmate.desktop.generated.resources.events_error_server
import com.sportmate.desktop.generated.resources.events_error_session
import com.sportmate.desktop.generated.resources.events_error_throttled
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun eventsErrorText(kind: NetworkFailureEnum): String = stringResource(
    when (kind) {
        NetworkFailureEnum.INVALID_INPUT -> Res.string.events_error_input
        NetworkFailureEnum.UNAUTHENTICATED -> Res.string.events_error_session
        NetworkFailureEnum.FORBIDDEN -> Res.string.events_error_forbidden
        NetworkFailureEnum.NOT_FOUND -> Res.string.events_error_not_found
        NetworkFailureEnum.CONFLICT -> Res.string.events_error_conflict
        NetworkFailureEnum.THROTTLED -> Res.string.events_error_throttled
        NetworkFailureEnum.CONNECTION, NetworkFailureEnum.TIMEOUT -> Res.string.events_error_connection
        NetworkFailureEnum.INVALID_RESPONSE -> Res.string.events_error_response
        NetworkFailureEnum.SERVER, NetworkFailureEnum.UNKNOWN_HTTP -> Res.string.events_error_server
    },
)
