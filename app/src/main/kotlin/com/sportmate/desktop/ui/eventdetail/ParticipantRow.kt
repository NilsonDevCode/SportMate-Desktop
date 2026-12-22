package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateSecondaryButton
import com.sportmate.desktop.core.component.SportMateStatusBadge
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.ParticipantDetailsBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_participant_name
import com.sportmate.desktop.generated.resources.participant_expel
import com.sportmate.desktop.generated.resources.participant_municipality
import com.sportmate.desktop.generated.resources.participant_locality
import com.sportmate.desktop.generated.resources.participant_geography_unknown
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun ParticipantRow(participant: ParticipantDetailsBo, canExpel: Boolean, onExpel: () -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT), verticalArrangement = Arrangement.spacedBy(SportMateDimension.spacingExtraSmall)) {
                Text(stringResource(Res.string.event_participant_name, participant.firstName, participant.lastName), style = MaterialTheme.typography.bodyLarge)
                Text(stringResource(Res.string.participant_municipality, participant.municipalityName ?: stringResource(Res.string.participant_geography_unknown)), style = MaterialTheme.typography.bodySmall)
                Text(stringResource(Res.string.participant_locality, participant.localityName ?: stringResource(Res.string.participant_geography_unknown)), style = MaterialTheme.typography.bodySmall)
            }
            SportMateStatusBadge(participantStatusLabel(participant.status), participantStatusTone(participant.status))
            if (canExpel) SportMateSecondaryButton(stringResource(Res.string.participant_expel), onExpel)
        }
    }
}
