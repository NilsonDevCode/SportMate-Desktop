package com.sportmate.desktop.data.remote

internal object EventNetworkConstant {
    const val AUTHORIZATION = "Authorization"
    const val SPORTS_PATH = "api/v1/sports"
    const val EVENTS_PATH = "api/v1/events"
    const val EVENT_ID = "eventId"
    const val EVENT_DETAIL_PATH = "$EVENTS_PATH/{$EVENT_ID}"
    const val MY_EVENTS_PATH = "$EVENTS_PATH/mine"
    const val PARTICIPANTS_PATH = "$EVENT_DETAIL_PATH/participants"
    const val CANCELLATION_PATH = "$EVENT_DETAIL_PATH/cancellation"
    const val MUNICIPALITY_ID = "municipalityId"
    const val LOCALITY_ID = "localityId"
    const val SPORT_ID = "sportId"
    const val ORGANIZER_TYPE = "organizerType"
    const val CATEGORY = "category"
    const val FROM = "from"
    const val TO = "to"
    const val AVAILABLE_ONLY = "availableOnly"
    const val TEXT = "text"
    const val PAGE = "page"
    const val SIZE = "size"
    const val REVISION = "revision"
}
