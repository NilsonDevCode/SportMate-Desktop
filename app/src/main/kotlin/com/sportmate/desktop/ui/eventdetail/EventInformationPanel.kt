package com.sportmate.desktop.ui.eventdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sportmate.desktop.core.component.SportMatePanel
import com.sportmate.desktop.core.component.SportMateStatusBadge
import com.sportmate.desktop.core.theme.SportMateDimension
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_detail_cancel_reason
import com.sportmate.desktop.generated.resources.event_detail_organizer
import com.sportmate.desktop.generated.resources.event_detail_revision
import com.sportmate.desktop.generated.resources.events_date
import com.sportmate.desktop.generated.resources.events_location
import com.sportmate.desktop.generated.resources.events_places
import com.sportmate.desktop.generated.resources.events_sport_unknown
import com.sportmate.desktop.ui.event.EventDateFormatter
import com.sportmate.desktop.ui.event.eventStatusLabel
import com.sportmate.desktop.ui.event.eventStatusTone
import com.sportmate.desktop.generated.resources.event_detail_ends_at
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun EventInformationPanel(event: EventBo, sport: SportBo?) {
    SportMatePanel(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(SportMateDimension.spacingMedium)) {
            Text(event.title, modifier = Modifier.weight(SportMateDimension.EQUAL_PANEL_WEIGHT), style = MaterialTheme.typography.headlineSmall)
            SportMateStatusBadge(eventStatusLabel(event.status), eventStatusTone(event.status))
        }
        Text(sport?.name ?: stringResource(Res.string.events_sport_unknown, event.sportId.toString()), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(Res.string.event_detail_organizer, event.organizerName))
        Text(event.description, style = MaterialTheme.typography.bodyLarge)
        Text(stringResource(Res.string.events_date, EventDateFormatter.format(event.startsAt, event.location.zoneId), event.location.zoneId.id))
        Text(stringResource(Res.string.event_detail_ends_at, EventDateFormatter.format(event.endsAt, event.location.zoneId), event.location.zoneId.id))
        Text(stringResource(Res.string.events_location, event.location.localityName, event.location.municipalityName))
        EventMapsButton(event.mapsUrl)
        Text(stringResource(Res.string.events_places, event.occupiedPlaces.toString(), event.capacity.toString(), event.availablePlaces.toString()))
        Text(stringResource(Res.string.event_detail_revision, event.revision.toString()), style = MaterialTheme.typography.bodySmall)
        event.cancellationReason?.takeIf(String::isNotBlank)?.let {
            Text(stringResource(Res.string.event_detail_cancel_reason, it), color = MaterialTheme.colorScheme.error)
        }
    }
}
