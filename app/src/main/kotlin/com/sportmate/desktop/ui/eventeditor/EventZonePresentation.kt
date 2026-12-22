package com.sportmate.desktop.ui.eventeditor

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_form_zone_canary
import com.sportmate.desktop.generated.resources.event_form_zone_ceuta
import com.sportmate.desktop.generated.resources.event_form_zone_mainland
import com.sportmate.desktop.ui.event.EventFilterOption
import java.time.ZoneId
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun eventZoneLabel(zone: ZoneId): String = when (zone.id) {
    EventFormConstant.MAINLAND_ZONE_ID -> stringResource(Res.string.event_form_zone_mainland)
    EventFormConstant.CANARY_ZONE_ID -> stringResource(Res.string.event_form_zone_canary)
    EventFormConstant.CEUTA_ZONE_ID -> stringResource(Res.string.event_form_zone_ceuta)
    else -> zone.id
}

@Composable
internal fun eventZoneOptions(): List<EventFilterOption<ZoneId>> = listOf(
    EventFilterOption(ZoneId.of(EventFormConstant.MAINLAND_ZONE_ID), stringResource(Res.string.event_form_zone_mainland)),
    EventFilterOption(ZoneId.of(EventFormConstant.CANARY_ZONE_ID), stringResource(Res.string.event_form_zone_canary)),
    EventFilterOption(ZoneId.of(EventFormConstant.CEUTA_ZONE_ID), stringResource(Res.string.event_form_zone_ceuta)),
)
