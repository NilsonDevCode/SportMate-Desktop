package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_error_title
import com.sportmate.desktop.generated.resources.events_retry
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventsErrorPanel(kind: NetworkFailureEnum, onRetry: () -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(Res.string.events_error_title), style = MaterialTheme.typography.titleLarge)
        Text(eventsErrorText(kind), color = MaterialTheme.colorScheme.error)
        if (kind != NetworkFailureEnum.UNAUTHENTICATED) {
            SportMatePrimaryButton(stringResource(Res.string.events_retry), onRetry)
        }
    }
}
