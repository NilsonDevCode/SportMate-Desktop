package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePrimaryButton
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_back_list
import com.sportmate.desktop.generated.resources.event_detail_cancel
import com.sportmate.desktop.generated.resources.event_form_edit
import com.sportmate.desktop.generated.resources.events_refresh
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventDetailActions(state: EventDetailUiState, onBack: () -> Unit, onEdit: (EventBo) -> Unit, onAction: (EventDetailAction) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingSmall)) {
        SportMateSecondaryButton(stringResource(Res.string.event_back_list), onBack, enabled = !state.isCancelling)
        SportMateSecondaryButton(stringResource(Res.string.events_refresh), { onAction(EventDetailAction.Refresh) }, enabled = !state.isLoading && !state.isCancelling && !state.isSessionInvalid)
        if (state.canManage) {
            SportMatePrimaryButton(stringResource(Res.string.event_form_edit), { state.event?.let(onEdit) })
            SportMateSecondaryButton(stringResource(Res.string.event_detail_cancel), { onAction(EventDetailAction.RequestCancellation) })
        }
    }
}
