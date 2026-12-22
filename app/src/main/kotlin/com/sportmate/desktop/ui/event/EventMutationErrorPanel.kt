package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_mutation_conflict
import com.sportmate.desktop.generated.resources.event_mutation_error_title
import com.sportmate.desktop.generated.resources.event_mutation_invalid
import com.sportmate.desktop.generated.resources.event_mutation_retry_after
import com.sportmate.desktop.generated.resources.event_mutation_uncertain
import com.sportmate.desktop.generated.resources.event_mutation_uncertain_title
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventMutationErrorPanel(failure: NetworkResult.Failure, uncertain: Boolean = false) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Text(
            stringResource(if (uncertain) Res.string.event_mutation_uncertain_title else Res.string.event_mutation_error_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.error,
        )
        Text(if (uncertain) stringResource(Res.string.event_mutation_uncertain) else when (failure.kind) {
            NetworkFailureEnum.INVALID_INPUT -> stringResource(Res.string.event_mutation_invalid)
            NetworkFailureEnum.CONFLICT -> stringResource(Res.string.event_mutation_conflict)
            else -> eventsErrorText(failure.kind)
        })
        failure.retryAfter?.takeIf(String::isNotBlank)?.let {
            Text(stringResource(Res.string.event_mutation_retry_after, it), style = MaterialTheme.typography.bodySmall)
        }
    }
}
