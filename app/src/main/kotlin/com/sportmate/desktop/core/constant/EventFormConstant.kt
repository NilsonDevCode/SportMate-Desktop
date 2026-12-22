package com.sportmate.desktop.core.constant

internal object EventFormConstant {
    const val MAX_TITLE_LENGTH = 120
    const val MAX_DESCRIPTION_LENGTH = 2000
    const val MAX_MAPS_URL_LENGTH = 2048
    const val MAX_REASON_LENGTH = 500
    const val MIN_CAPACITY = 1
    val maxCapacityDigits = Int.MAX_VALUE.toString().length
    const val DESCRIPTION_MIN_LINES = 4
    const val REASON_MIN_LINES = 3
    const val EMPTY_PLACES = 0L
    const val MAINLAND_ZONE_ID = "Europe/Madrid"
    const val CANARY_ZONE_ID = "Atlantic/Canary"
    const val CEUTA_ZONE_ID = "Africa/Ceuta"
}
