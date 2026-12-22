package com.sportmate.desktop.data.remote

internal object HttpStatusConstant {
    const val BAD_REQUEST = 400
    const val UNAUTHORIZED = 401
    const val FORBIDDEN = 403
    const val NOT_FOUND = 404
    const val CONFLICT = 409
    const val TOO_MANY_REQUESTS = 429
    val SERVER_ERRORS = 500..599
    const val RETRY_AFTER = "Retry-After"
}
