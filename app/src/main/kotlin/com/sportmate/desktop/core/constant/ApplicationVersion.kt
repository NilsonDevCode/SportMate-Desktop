package com.sportmate.desktop.core.constant

import java.util.Properties

private const val RESOURCE_NAME = "/sportmate-version.properties"
private const val VERSION_KEY = "version"

internal object ApplicationVersion {
    val value: String? by lazy {
        javaClass.getResourceAsStream(RESOURCE_NAME)?.use { stream ->
            Properties().apply { load(stream) }.getProperty(VERSION_KEY)
        }
    }
}
