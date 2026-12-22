package com.sportmate.desktop.ui.event

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

internal object EventDateFormatter {
    private val formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)

    fun format(startsAt: Instant, zoneId: ZoneId): String = formatter.format(startsAt.atZone(zoneId))
}
