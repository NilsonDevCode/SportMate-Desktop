package com.sportmate.desktop.data.remote

internal object NetworkConstant {
    const val BASE_URL = "https://sportmate-api-573238991808.europe-west2.run.app/"
    const val COUNTRIES_PATH = "api/v1/geography/countries"
    const val JSON_MEDIA_TYPE = "application/json"
    const val CONNECT_TIMEOUT_SECONDS = 15L
    const val READ_TIMEOUT_SECONDS = 60L
    const val WRITE_TIMEOUT_SECONDS = 30L
    const val CALL_TIMEOUT_SECONDS = 75L
}
