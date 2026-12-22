package com.sportmate.desktop.data.repository

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import java.nio.file.Files
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.junit.Rule
import org.junit.rules.TemporaryFolder

class PersistentThemePreferenceRepositoryTest {
    @get:Rule
    val temporary = TemporaryFolder()

    @Test
    fun defaultsToDarkWhenNoPreferenceExists() {
        assertEquals(ThemePreferenceEnum.DARK, PersistentThemePreferenceRepository(temporary.root.toPath()).preference.value)
    }

    @Test
    fun persistsLightAndDarkAcrossRepositoryInstances() = runTest {
        val directory = temporary.root.toPath()
        val first = PersistentThemePreferenceRepository(directory)
        first.setPreference(ThemePreferenceEnum.LIGHT)
        val second = PersistentThemePreferenceRepository(directory)
        assertEquals(ThemePreferenceEnum.LIGHT, first.preference.value)
        assertEquals(ThemePreferenceEnum.LIGHT, second.preference.value)
        second.setPreference(ThemePreferenceEnum.DARK)
        assertEquals(ThemePreferenceEnum.DARK, PersistentThemePreferenceRepository(directory).preference.value)
    }

    @Test
    fun invalidSavedPreferenceFallsBackToDark() {
        val directory = temporary.root.toPath()
        Files.writeString(directory.resolve(THEME_FILE), INVALID_THEME)
        assertEquals(ThemePreferenceEnum.DARK, PersistentThemePreferenceRepository(directory).preference.value)
    }

    @Test
    fun failedWriteDoesNotPublishUnsavedPreference() = runTest {
        val blockedDirectory = temporary.root.toPath().resolve(BLOCKED_DIRECTORY)
        Files.writeString(blockedDirectory, INVALID_THEME)
        val repository = PersistentThemePreferenceRepository(blockedDirectory)
        assertFailsWith<java.io.IOException> { repository.setPreference(ThemePreferenceEnum.LIGHT) }
        assertEquals(ThemePreferenceEnum.DARK, repository.preference.value)
    }

    private companion object {
        const val BLOCKED_DIRECTORY = "blocked"
        const val THEME_FILE = "theme.txt"
        const val INVALID_THEME = "SYSTEM"
    }
}
