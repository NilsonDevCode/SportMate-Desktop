package com.sportmate.desktop.domain.model

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset

internal object EventDateTimePolicy {
    fun validOffsets(date: LocalDate?, time: LocalTime?, zone: ZoneId?): List<ZoneOffset> {
        if (date == null || time == null || zone == null) return emptyList()
        return zone.rules.getValidOffsets(LocalDateTime.of(date, time))
    }

    fun resolve(date: LocalDate?, time: LocalTime?, zone: ZoneId?, offset: ZoneOffset?): Instant? {
        if (date == null || time == null || zone == null) return null
        val offsets = validOffsets(date, time, zone)
        val selected = offsets.singleOrNull() ?: offset?.takeIf { it in offsets } ?: return null
        return LocalDateTime.of(date, time).toInstant(selected)
    }
}
