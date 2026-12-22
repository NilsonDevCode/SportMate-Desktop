package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.model.ParticipantPageBo

internal interface EventRepository {
    suspend fun events(filter: EventFilterBo, page: PageRequestBo): NetworkResult<EventPageBo>
    suspend fun myEvents(page: PageRequestBo): NetworkResult<EventPageBo>
    suspend fun detail(eventId: String): NetworkResult<EventBo>
    suspend fun participants(eventId: String, page: PageRequestBo): NetworkResult<ParticipantPageBo>
    suspend fun create(draft: EventDraftBo): NetworkResult<EventBo>
    suspend fun update(eventId: String, revision: Long, draft: EventDraftBo): NetworkResult<EventBo>
    suspend fun cancel(eventId: String, reason: String): NetworkResult<EventBo>
}
