package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateStatusBadge
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ParticipantBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_participant_name
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ParticipantRow(participant: ParticipantBo) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium), verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(Res.string.event_participant_name, participant.firstName, participant.lastName), modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT), style = MaterialTheme.typography.bodyLarge)
            SportMateStatusBadge(participantStatusLabel(participant.status), participantStatusTone(participant.status))
        }
    }
}
