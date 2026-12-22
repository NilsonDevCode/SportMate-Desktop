package com.sportmate.desktop.domain.model

import com.sportmate.desktop.ui.eventworkflow.EventWorkflowFixture
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class EventDraftPolicyTest {
    private val fixture = EventWorkflowFixture
    private val original = fixture.existing
    private val candidate = EventDraftCandidateBo(
        original.sportId, original.localityId, original.title, original.description, original.mapsUrl,
        original.capacity, original.startsAt, original.endsAt, null,
    )

    @Test
    fun endMustBeStrictlyAfterStart() {
        for (end in listOf(null, original.startsAt, original.startsAt.minusSeconds(1))) {
            val result = assertIs<EventDraftValidation.Invalid>(
                EventDraftPolicy.validate(candidate.copy(endsAt = end), fixture.context, fixture.sports, null, fixture.now),
            )
            assertTrue(EventDraftIssueEnum.END_DATE_TIME in result.issues)
        }
    }

    @Test
    fun invalidTerritoryCapacityAndReschedulingAreRejectedTogether() {
        val changed = candidate.copy(
            localityId = fixture.otherLocality.id,
            capacity = 1,
            startsAt = original.startsAt.plusSeconds(3600),
        )
        val result = assertIs<EventDraftValidation.Invalid>(
            EventDraftPolicy.validate(changed, fixture.localContext, fixture.sports, original, fixture.now),
        )
        assertTrue(EventDraftIssueEnum.LOCALITY in result.issues)
        assertTrue(EventDraftIssueEnum.OCCUPIED_CAPACITY in result.issues)
        assertTrue(EventDraftIssueEnum.CHANGE_REASON in result.issues)
        val corrected = changed.copy(localityId = fixture.locality.id, capacity = 8, changeReason = "  Cambio de horario  ")
        val valid = assertIs<EventDraftValidation.Valid>(
            EventDraftPolicy.validate(corrected, fixture.localContext, fixture.sports, original, fixture.now),
        ).draft
        assertEquals(fixture.localContext.municipalityId, valid.municipalityId)
        assertEquals("Cambio de horario", valid.changeReason)
    }

    @Test
    fun daylightSavingGapAndOverlapCannotSilentlyShiftEvent() {
        val madrid = ZoneId.of("Europe/Madrid")
        val canary = ZoneId.of("Atlantic/Canary")
        val gapDate = LocalDate.of(2030, 3, 31)
        val overlapDate = LocalDate.of(2030, 10, 27)
        val ambiguous = LocalTime.of(2, 30)
        assertNull(EventDateTimePolicy.resolve(gapDate, ambiguous, madrid, null))
        assertNull(EventDateTimePolicy.resolve(overlapDate, ambiguous, madrid, null))
        val offsets = EventDateTimePolicy.validOffsets(overlapDate, ambiguous, madrid)
        assertEquals(2, offsets.size)
        assertEquals(Instant.parse("2030-10-27T00:30:00Z"), EventDateTimePolicy.resolve(overlapDate, ambiguous, madrid, ZoneOffset.ofHours(2)))
        assertEquals(Instant.parse("2030-10-27T01:30:00Z"), EventDateTimePolicy.resolve(overlapDate, ambiguous, madrid, ZoneOffset.ofHours(1)))
        val winterDate = LocalDate.of(2030, 1, 20)
        val time = LocalTime.of(17, 0)
        assertEquals(Instant.parse("2030-01-20T16:00:00Z"), EventDateTimePolicy.resolve(winterDate, time, madrid, null))
        assertEquals(Instant.parse("2030-01-20T17:00:00Z"), EventDateTimePolicy.resolve(winterDate, time, canary, null))
    }

    @Test
    fun rejectsDeceptiveOrNonHttpsMapsLinksBeforeSendingDraft() {
        val links = listOf(
            "https://www.google.com.evil.example/maps/anything",
            "https://www.google.com@evil.example/maps/anything",
            "http://www.google.com/maps/anything",
            "https://www.google.com/search?q=unrelated",
        )
        links.forEach { link ->
            val result = assertIs<EventDraftValidation.Invalid>(
                EventDraftPolicy.validate(candidate.copy(mapsUrl = link), fixture.context, fixture.sports, null, fixture.now),
            )
            assertTrue(EventDraftIssueEnum.MAPS_URL in result.issues)
        }
        assertIs<EventDraftValidation.Valid>(
            EventDraftPolicy.validate(candidate, fixture.context, fixture.sports, null, fixture.now),
        )
    }
}
