package com.sportmate.desktop.data.repository

import com.sportmate.desktop.domain.model.ThemePreferenceEnum
import com.sportmate.desktop.domain.repository.ThemePreferenceRepository
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.logging.Level
import java.util.logging.Logger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

private const val LOCAL_APP_DATA = "LOCALAPPDATA"
private const val DIRECTORY = "SportMateDesktop/preferences"
private const val FILE_NAME = "theme.txt"
private const val TEMP_PREFIX = "theme-"
private const val TEMP_SUFFIX = ".tmp"
private const val READ_FAILURE = "Could not read theme preference"

internal class PersistentThemePreferenceRepository(
    private val directory: Path = Path.of(requireNotNull(System.getenv(LOCAL_APP_DATA)), DIRECTORY),
) : ThemePreferenceRepository {
    private val file = directory.resolve(FILE_NAME)
    private val mutex = Mutex()
    private val mutablePreference = MutableStateFlow(readPreference())
    override val preference: StateFlow<ThemePreferenceEnum> = mutablePreference.asStateFlow()

    override suspend fun setPreference(preference: ThemePreferenceEnum) = mutex.withLock {
        withContext(Dispatchers.IO) { writePreference(preference) }
        mutablePreference.value = preference
    }

    private fun readPreference(): ThemePreferenceEnum = try {
        if (Files.notExists(file)) ThemePreferenceEnum.DARK
        else {
            val saved = Files.readString(file).trim()
            ThemePreferenceEnum.entries.firstOrNull { it.name == saved } ?: ThemePreferenceEnum.DARK
        }
    } catch (error: IOException) {
        Logger.getLogger(javaClass.name).log(Level.WARNING, READ_FAILURE, error)
        ThemePreferenceEnum.DARK
    } catch (error: SecurityException) {
        Logger.getLogger(javaClass.name).log(Level.WARNING, READ_FAILURE, error)
        ThemePreferenceEnum.DARK
    }

    private fun writePreference(preference: ThemePreferenceEnum) {
        Files.createDirectories(directory)
        val temporary = Files.createTempFile(directory, TEMP_PREFIX, TEMP_SUFFIX)
        try {
            Files.writeString(temporary, preference.name)
            replaceFile(temporary)
        } finally {
            Files.deleteIfExists(temporary)
        }
    }

    private fun replaceFile(temporary: Path) {
        try {
            Files.move(temporary, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING)
        } catch (_: AtomicMoveNotSupportedException) {
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING)
        }
    }
}
