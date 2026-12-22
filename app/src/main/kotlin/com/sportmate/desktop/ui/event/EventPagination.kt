package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.constant.PageConstant
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.events_next
import com.sportmate.desktop.generated.resources.events_page
import com.sportmate.desktop.generated.resources.events_previous
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventPagination(state: EventsUiState, onAction: (EventsAction) -> Unit) {
    val page = state.page ?: return
    if (page.totalPages <= PageConstant.MIN_SIZE && page.page == PageConstant.FIRST_PAGE) return
    Surface(color = MaterialTheme.colorScheme.surface) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(SportMateDimension.spacingMedium),
            horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SportMateSecondaryButton(
                text = stringResource(Res.string.events_previous),
                onClick = { onAction(EventsAction.PreviousPage) },
                enabled = state.hasPreviousPage,
            )
            Text(stringResource(Res.string.events_page, page.page.inc().toString(), page.totalPages.toString()))
            SportMateSecondaryButton(
                text = stringResource(Res.string.events_next),
                onClick = { onAction(EventsAction.NextPage) },
                enabled = state.hasNextPage,
            )
        }
    }
}
