package com.sportmate.desktop.core.constant

import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ApplicationVersionTest {
    @Test
    fun versionIsGeneratedFromBuildConfiguration() {
        val version = assertNotNull(ApplicationVersion.value)
        assertTrue(version.matches(VERSION_PATTERN))
    }

    private companion object {
        val VERSION_PATTERN = Regex("[0-9]+[.][0-9]+[.][0-9]+")
    }
}
