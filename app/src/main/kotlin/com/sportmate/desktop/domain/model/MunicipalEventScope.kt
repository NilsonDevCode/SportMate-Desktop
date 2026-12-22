package com.sportmate.desktop.domain.model

internal object MunicipalEventScope {
    fun allowsLocality(context: MunicipalContextBo, localityId: Long): Boolean =
        context.localities.any { it.id == localityId } &&
            (context.managementScope == MunicipalManagementScopeEnum.MUNICIPALITY ||
                context.assignedLocalityId == localityId)

    fun allowsEvent(context: MunicipalContextBo, event: EventBo): Boolean =
        event.organizerType == EventOrganizerTypeEnum.MUNICIPAL &&
            event.townHallId == context.townHallId && event.municipalityId == context.municipalityId &&
            allowsLocality(context, event.localityId)
}
