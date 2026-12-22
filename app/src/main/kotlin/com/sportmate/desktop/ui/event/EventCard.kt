package com.sportmate.desktop.ui.event

import androidx.compose.foundation.layout.Arrangement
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
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_detail_open
import com.sportmate.desktop.generated.resources.events_date
import com.sportmate.desktop.generated.resources.events_location
import com.sportmate.desktop.generated.resources.events_places
import com.sportmate.desktop.generated.resources.events_sport_unknown
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventCard(event: EventBo, sport: SportBo?, onOpen: () -> Unit) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                event.title,
                modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT),
                style = MaterialTheme.typography.titleLarge,
            )
            SportMateStatusBadge(eventStatusLabel(event.status), eventStatusTone(event.status))
        }
        Text(
            sport?.name ?: stringResource(Res.string.events_sport_unknown, event.sportId.toString()),
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            stringResource(Res.string.events_date, EventDateFormatter.format(event.startsAt, event.location.zoneId), event.location.zoneId.id),
            style = MaterialTheme.typography.bodyMedium,
        )
        val location = event.location
        Text(
            stringResource(Res.string.events_location, location.localityName, location.municipalityName),
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            stringResource(Res.string.events_places, event.occupiedPlaces.toString(), event.capacity.toString(), event.availablePlaces.toString()),
            style = MaterialTheme.typography.bodyLarge,
        )
        SportMateSecondaryButton(stringResource(Res.string.event_detail_open), onOpen)
    }
}
