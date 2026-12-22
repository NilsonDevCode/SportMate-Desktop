package com.sportmate.desktop.ui.eventdetail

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
internal fun ParticipantPagination(state: EventDetailUiState, onAction: (EventDetailAction) -> Unit) {
    val page = state.participants ?: return
    if (page.totalPages <= PageConstant.MIN_SIZE && page.page == PageConstant.FIRST_PAGE) return
    Surface(color = MaterialTheme.colorScheme.surface) {
        Row(modifier = Modifier.fillMaxWidth().padding(SportMateDimension.spacingMedium), horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium, Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
            SportMateSecondaryButton(stringResource(Res.string.events_previous), { onAction(EventDetailAction.PreviousPage) }, enabled = state.hasPreviousPage && !state.isCancelling)
            Text(stringResource(Res.string.events_page, page.page.inc().toString(), page.totalPages.toString()))
            SportMateSecondaryButton(stringResource(Res.string.events_next), { onAction(EventDetailAction.NextPage) }, enabled = state.hasNextPage && !state.isCancelling)
        }
    }
}
