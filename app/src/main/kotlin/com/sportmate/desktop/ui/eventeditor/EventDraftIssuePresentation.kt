package com.sportmate.desktop.ui.eventeditor

import androidx.compose.runtime.Composable
import com.sportmate.desktop.core.constant.EventFormConstant
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.generated.resources.Res
import com.sportmate.desktop.generated.resources.event_validation_capacity
import com.sportmate.desktop.generated.resources.event_validation_date_time
import com.sportmate.desktop.generated.resources.event_validation_description
import com.sportmate.desktop.generated.resources.event_validation_future
import com.sportmate.desktop.generated.resources.event_validation_locality
import com.sportmate.desktop.generated.resources.event_validation_maps
import com.sportmate.desktop.generated.resources.event_validation_occupied
import com.sportmate.desktop.generated.resources.event_validation_reason
import com.sportmate.desktop.generated.resources.event_validation_scope
import com.sportmate.desktop.generated.resources.event_validation_sport
import com.sportmate.desktop.generated.resources.event_validation_state
import com.sportmate.desktop.generated.resources.event_validation_title
import com.sportmate.desktop.generated.resources.event_validation_end_date_time
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun eventDraftIssueText(issue: EventDraftIssueEnum): String = when (issue) {
    EventDraftIssueEnum.SPORT -> stringResource(Res.string.event_validation_sport)
    EventDraftIssueEnum.LOCALITY -> stringResource(Res.string.event_validation_locality)
    EventDraftIssueEnum.TITLE -> stringResource(Res.string.event_validation_title, EventFormConstant.MAX_TITLE_LENGTH.toString())
    EventDraftIssueEnum.DESCRIPTION -> stringResource(Res.string.event_validation_description, EventFormConstant.MAX_DESCRIPTION_LENGTH.toString())
    EventDraftIssueEnum.MAPS_URL -> stringResource(Res.string.event_validation_maps, EventFormConstant.MAX_MAPS_URL_LENGTH.toString())
    EventDraftIssueEnum.CAPACITY -> stringResource(Res.string.event_validation_capacity)
    EventDraftIssueEnum.OCCUPIED_CAPACITY -> stringResource(Res.string.event_validation_occupied)
    EventDraftIssueEnum.DATE_TIME -> stringResource(Res.string.event_validation_date_time)
    EventDraftIssueEnum.END_DATE_TIME -> stringResource(Res.string.event_validation_end_date_time)
    EventDraftIssueEnum.FUTURE_DATE -> stringResource(Res.string.event_validation_future)
    EventDraftIssueEnum.CHANGE_REASON -> stringResource(Res.string.event_validation_reason, EventFormConstant.MAX_REASON_LENGTH.toString())
    EventDraftIssueEnum.SCOPE -> stringResource(Res.string.event_validation_scope)
    EventDraftIssueEnum.EVENT_STATE -> stringResource(Res.string.event_validation_state)
}
