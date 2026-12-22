package com.sportmate.desktop.domain.model

import com.sportmate.desktop.core.constant.EventFormConstant
import java.net.URI
import java.util.Locale

private const val HTTPS = "https"
private const val GOOGLE_HOST = "google.com"
private const val GOOGLE_WWW_HOST = "www.google.com"
private const val GOOGLE_MAPS_HOST = "maps.google.com"
private const val GOOGLE_SHORT_HOST = "maps.app.goo.gl"
private const val LEGACY_SHORT_HOST = "goo.gl"
private const val MAPS_PATH = "/maps"
private const val ROOT_PATH = "/"
private const val DEFAULT_PORT = -1
private const val HTTPS_PORT = 443

internal object EventMapsUrlPolicy {
    fun validatedUri(value: String): URI? {
        val candidate = value.trim()
        if (candidate.isEmpty() || candidate.length > EventFormConstant.MAX_MAPS_URL_LENGTH) return null
        val uri = runCatching { URI(candidate) }.getOrNull() ?: return null
        if (!isSafeHttps(uri)) return null
        return uri.takeIf(::isMapsLocation)
    }

    private fun isSafeHttps(uri: URI): Boolean =
        uri.scheme.equals(HTTPS, ignoreCase = true) && uri.rawUserInfo == null &&
            uri.port in setOf(DEFAULT_PORT, HTTPS_PORT) && uri.host != null

    private fun isMapsLocation(uri: URI): Boolean {
        val path = uri.path.orEmpty()
        val mapsPath = path == MAPS_PATH || path.startsWith(MAPS_PATH + ROOT_PATH)
        return when (uri.host.lowercase(Locale.ROOT)) {
            GOOGLE_HOST, GOOGLE_WWW_HOST, LEGACY_SHORT_HOST -> mapsPath
            GOOGLE_MAPS_HOST -> path.isEmpty() || path == ROOT_PATH || mapsPath
            GOOGLE_SHORT_HOST -> path.isNotBlank() && path != ROOT_PATH
            else -> false
        }
    }
}
