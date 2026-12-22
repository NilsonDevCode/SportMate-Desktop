package com.sportmate.desktop.domain.model

import com.sportmate.desktop.core.constant.EventFormConstant
import java.time.Instant

internal object EventDraftPolicy {
    fun validate(
        candidate: EventDraftCandidateBo,
        context: MunicipalContextBo,
        sports: List<SportBo>,
        original: EventBo?,
        now: Instant,
    ): EventDraftValidation {
        val issues = fieldIssues(candidate, context, sports, now).toMutableSet()
        if (original != null) issues.addAll(updateIssues(candidate, context, original))
        if (issues.isNotEmpty()) return EventDraftValidation.Invalid(issues)
        return EventDraftValidation.Valid(toDraft(candidate, context))
    }

    private fun fieldIssues(
        value: EventDraftCandidateBo,
        context: MunicipalContextBo,
        sports: List<SportBo>,
        now: Instant,
    ): Set<EventDraftIssueEnum> = buildSet {
        if (sports.none { it.id == value.sportId }) add(EventDraftIssueEnum.SPORT)
        if (value.localityId?.let { MunicipalEventScope.allowsLocality(context, it) } != true) {
            add(EventDraftIssueEnum.LOCALITY)
        }
        if (!validText(value.title, EventFormConstant.MAX_TITLE_LENGTH)) add(EventDraftIssueEnum.TITLE)
        if (!validText(value.description, EventFormConstant.MAX_DESCRIPTION_LENGTH)) add(EventDraftIssueEnum.DESCRIPTION)
        if (EventMapsUrlPolicy.validatedUri(value.mapsUrl) == null) add(EventDraftIssueEnum.MAPS_URL)
        if (value.capacity == null || value.capacity < EventFormConstant.MIN_CAPACITY) add(EventDraftIssueEnum.CAPACITY)
        if (value.startsAt == null) add(EventDraftIssueEnum.DATE_TIME)
        else if (!value.startsAt.isAfter(now)) add(EventDraftIssueEnum.FUTURE_DATE)
        if (value.endsAt == null || value.startsAt?.let { !value.endsAt.isAfter(it) } == true) {
            add(EventDraftIssueEnum.END_DATE_TIME)
        }
        if (value.changeReason.orEmpty().trim().length > EventFormConstant.MAX_REASON_LENGTH) {
            add(EventDraftIssueEnum.CHANGE_REASON)
        }
    }

    private fun updateIssues(
        value: EventDraftCandidateBo,
        context: MunicipalContextBo,
        original: EventBo,
    ): Set<EventDraftIssueEnum> = buildSet {
        if (!MunicipalEventScope.allowsEvent(context, original)) add(EventDraftIssueEnum.SCOPE)
        if (original.status != EventStatusEnum.PUBLISHED) add(EventDraftIssueEnum.EVENT_STATE)
        if (value.capacity != null && value.capacity.toLong() < original.occupiedPlaces) {
            add(EventDraftIssueEnum.OCCUPIED_CAPACITY)
        }
        if (requiresReason(value, original) && value.changeReason.isNullOrBlank()) {
            add(EventDraftIssueEnum.CHANGE_REASON)
        }
    }

    fun requiresReason(value: EventDraftCandidateBo, original: EventBo): Boolean =
        original.occupiedPlaces > EventFormConstant.EMPTY_PLACES && (value.startsAt != original.startsAt ||
            value.endsAt != original.endsAt || value.localityId != original.localityId || value.mapsUrl.trim() != original.mapsUrl ||
            value.sportId != original.sportId)

    fun validCancellationReason(value: String): Boolean =
        validText(value, EventFormConstant.MAX_REASON_LENGTH)

    private fun validText(value: String, maxLength: Int): Boolean =
        value.isNotBlank() && value.trim().length <= maxLength

    private fun toDraft(value: EventDraftCandidateBo, context: MunicipalContextBo): EventDraftBo = EventDraftBo(
        sportId = requireNotNull(value.sportId),
        municipalityId = context.municipalityId,
        localityId = requireNotNull(value.localityId),
        title = value.title.trim(),
        description = value.description.trim(),
        mapsUrl = value.mapsUrl.trim(),
        capacity = requireNotNull(value.capacity),
        startsAt = requireNotNull(value.startsAt),
        endsAt = requireNotNull(value.endsAt),
        changeReason = value.changeReason?.trim()?.takeIf(String::isNotEmpty),
    )
}
