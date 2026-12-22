package com.sportmate.desktop.domain.model

import com.sportmate.desktop.core.constant.EventHistoryConstant

internal object EventHistoryPolicy {
    fun isHistorical(status: EventStatusEnum?): Boolean =
        status == EventStatusEnum.COMPLETED || status == EventStatusEnum.CANCELLED

    fun allowsDeletion(deletion: EventHistoryDeletionBo, context: MunicipalContextBo, events: List<EventBo>): Boolean {
        val eligible = events.filter { isHistorical(it.status) && MunicipalEventScope.allowsEvent(context, it) }
            .map { it.id }.toSet()
        return when (deletion) {
            is EventHistoryDeletionBo.Single -> deletion.eventId.isNotBlank() && deletion.eventId in eligible
            is EventHistoryDeletionBo.Selection -> deletion.eventIds.isNotEmpty() &&
                deletion.eventIds.size <= EventHistoryConstant.MAX_BULK_SIZE &&
                deletion.eventIds.all { it.isNotBlank() && it in eligible }
            is EventHistoryDeletionBo.Clear -> context.managementScope == MunicipalManagementScopeEnum.MUNICIPALITY ||
                context.assignedLocalityId?.let { MunicipalEventScope.allowsLocality(context, it) } == true
        }
    }
}
