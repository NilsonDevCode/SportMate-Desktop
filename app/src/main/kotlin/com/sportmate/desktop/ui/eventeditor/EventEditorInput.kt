package com.sportmate.desktop.ui.eventeditor

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDateTimePolicy
import com.sportmate.desktop.domain.model.EventDraftCandidateBo
import com.sportmate.desktop.domain.model.MunicipalContextBo
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset

internal data class EventEditorInput(
    val sportId: Long? = null,
    val localityId: Long? = null,
    val title: String = "",
    val description: String = "",
    val mapsUrl: String = "",
    val capacity: String = "",
    val date: LocalDate? = null,
    val time: LocalTime? = null,
    val zone: ZoneId? = null,
    val offset: ZoneOffset? = null,
    val endDate: LocalDate? = null,
    val endTime: LocalTime? = null,
    val endOffset: ZoneOffset? = null,
    val changeReason: String = "",
) {
    val validOffsets: List<ZoneOffset> get() = EventDateTimePolicy.validOffsets(date, time, zone)

    val validEndOffsets: List<ZoneOffset> get() = EventDateTimePolicy.validOffsets(endDate, endTime, zone)

    fun toCandidate() = EventDraftCandidateBo(
        sportId = sportId,
        localityId = localityId,
        title = title,
        description = description,
        mapsUrl = mapsUrl,
        capacity = capacity.toIntOrNull(),
        startsAt = EventDateTimePolicy.resolve(date, time, zone, offset),
        endsAt = EventDateTimePolicy.resolve(endDate, endTime, zone, endOffset),
        changeReason = changeReason,
    )

    companion object {
        fun forCreation(context: MunicipalContextBo) = EventEditorInput(
            localityId = context.assignedLocalityId ?: context.localities.singleOrNull()?.id,
        )

        fun fromEvent(event: EventBo): EventEditorInput {
            val zoned = event.startsAt.atZone(event.location.zoneId)
            val end = event.endsAt.atZone(event.location.zoneId)
            return EventEditorInput(
                sportId = event.sportId,
                localityId = event.localityId,
                title = event.title,
                description = event.description,
                mapsUrl = event.mapsUrl,
                capacity = event.capacity.toString(),
                date = zoned.toLocalDate(),
                time = zoned.toLocalTime(),
                zone = zoned.zone,
                offset = zoned.offset,
                endDate = end.toLocalDate(),
                endTime = end.toLocalTime(),
                endOffset = end.offset,
            )
        }
    }
}
