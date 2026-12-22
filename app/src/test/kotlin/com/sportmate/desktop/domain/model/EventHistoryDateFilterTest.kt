package com.sportmate.desktop.domain.model

import java.time.Instant
import java.time.ZoneId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertNotNull

class EventHistoryDateFilterTest {
    @Test
    fun localDayUsesInclusiveStartAndExclusiveEndAcrossDst() {
        val range = EventHistoryDateFilterBo("2026-03-29", "2026-03-29", ZoneId.of("Europe/Madrid"))
        val result = assertNotNull(range.applyTo(EventFilterBo()))
        assertEquals(Instant.parse("2026-03-28T23:00:00Z"), result.from)
        assertEquals(Instant.parse("2026-03-29T22:00:00Z"), result.to)
    }

    @Test
    fun rejectsInvalidAndInvertedDates() {
        assertNull(EventHistoryDateFilterBo("2026-02-30", "").applyTo(EventFilterBo()))
        assertNull(EventHistoryDateFilterBo("2026-12-25", "2026-12-24").applyTo(EventFilterBo()))
    }

    @Test
    fun emptyDatesRemoveBothLimits() {
        val result = assertNotNull(EventHistoryDateFilterBo().applyTo(EventFilterBo(from = Instant.EPOCH, to = Instant.EPOCH)))
        assertNull(result.from)
        assertNull(result.to)
    }
}
