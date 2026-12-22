package com.sportmate.desktop.domain.model

import com.sportmate.desktop.core.constant.EventFormConstant
import java.time.DateTimeException
import java.time.LocalDate
import java.time.ZoneId

internal data class EventHistoryDateFilterBo(
    val fromDate: String = "",
    val toDate: String = "",
    val zone: ZoneId = ZoneId.of(EventFormConstant.MAINLAND_ZONE_ID),
) {
    fun applyTo(filter: EventFilterBo): EventFilterBo? {
        return try {
            val from = fromDate.trim().takeIf(String::isNotEmpty)?.let(LocalDate::parse)
            val to = toDate.trim().takeIf(String::isNotEmpty)?.let(LocalDate::parse)
            if (from != null && to != null && from.isAfter(to)) return null
            filter.copy(
                from = from?.atStartOfDay(zone)?.toInstant(),
                to = to?.plusDays(1)?.atStartOfDay(zone)?.toInstant(),
            )
        } catch (_: DateTimeException) {
            null
        }
    }
}
