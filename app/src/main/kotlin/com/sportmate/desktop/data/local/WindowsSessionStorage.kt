package com.sportmate.desktop.data.local

import com.sportmate.desktop.data.dto.AuthTokenResponseDto
import com.sportmate.desktop.data.mapper.AuthSessionMapper
import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.repository.SessionStorage
import com.sun.jna.platform.win32.Crypt32Util
import com.sun.jna.platform.win32.WinCrypt
import java.nio.channels.FileChannel
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

private const val LOCAL_APP_DATA = "LOCALAPPDATA"
private const val DIRECTORY = "SportMateDesktop/session"
private const val SESSION_FILE = "session.dpapi"
private const val LOCK_FILE = "session.lock"
private const val TEMP_PREFIX = "session-"
private const val TEMP_SUFFIX = ".tmp"

internal class WindowsSessionStorage(private val directory: Path = Path.of(requireNotNull(System.getenv(LOCAL_APP_DATA)), DIRECTORY)) : SessionStorage, AutoCloseable {
    private val file = directory.resolve(SESSION_FILE)
    private var channel: FileChannel? = null
    private fun ensureLock() {
        if (channel != null) return
        Files.createDirectories(directory)
        val opened = FileChannel.open(directory.resolve(LOCK_FILE), StandardOpenOption.CREATE, StandardOpenOption.WRITE)
        try {
            check(opened.tryLock() != null)
            channel = opened
        } catch (error: Exception) {
            opened.close()
            throw error
        }
    }

    override suspend fun read(): AuthSessionBo? = withContext(Dispatchers.IO) {
        ensureLock()
        if (Files.notExists(file)) return@withContext null
        val plain = Crypt32Util.cryptUnprotectData(Files.readAllBytes(file), WinCrypt.CRYPTPROTECT_UI_FORBIDDEN)
        try { AuthSessionMapper.map(Json.decodeFromString<AuthTokenResponseDto>(plain.decodeToString())) }
        finally { plain.fill(0) }
    }

    override suspend fun write(session: AuthSessionBo): Unit = withContext<Unit>(Dispatchers.IO) {
        ensureLock()
        val dto = AuthTokenResponseDto(session.accessToken, session.refreshToken, session.tokenType, session.accessTokenExpiresAt.toString(), session.refreshTokenExpiresAt.toString())
        val plain = Json.encodeToString(AuthTokenResponseDto.serializer(), dto).encodeToByteArray()
        val encrypted = try { Crypt32Util.cryptProtectData(plain, WinCrypt.CRYPTPROTECT_UI_FORBIDDEN) } finally { plain.fill(0) }
        val temporary = Files.createTempFile(directory, TEMP_PREFIX, TEMP_SUFFIX)
        try {
            Files.write(temporary, encrypted)
            FileChannel.open(temporary, StandardOpenOption.WRITE).use { it.force(true) }
            Files.move(temporary, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING)
        } finally { Files.deleteIfExists(temporary) }
    }

    override suspend fun clear(): Unit = withContext<Unit>(Dispatchers.IO) {
        ensureLock()
        Files.deleteIfExists(file)
    }

    override fun close() { channel?.close(); channel = null }
}
