package com.sportmate.desktop.data.local

import com.sportmate.desktop.domain.model.AuthSessionBo
import java.nio.file.Files
import java.time.Instant
import java.util.UUID
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class WindowsSessionStorageTest {
    @Test
    fun encryptedSessionSurvivesReopeningAndCanBeCleared() = runTest {
        if (!System.getProperty("os.name").startsWith("Windows", ignoreCase = true)) return@runTest
        val directory = Files.createTempDirectory("sportmate-dpapi-test-")
        val file = directory.resolve("session.dpapi")
        val session = AuthSessionBo(
            UUID.randomUUID().toString(),
            UUID.randomUUID().toString(),
            "Bearer",
            Instant.now().plusSeconds(900),
            Instant.now().plusSeconds(3600),
        )
        try {
            WindowsSessionStorage(directory).use { storage ->
                assertNull(storage.read())
                storage.write(session)
                assertTrue(Files.exists(file))
                val encrypted = Files.readAllBytes(file).decodeToString()
                assertFalse(encrypted.contains(session.accessToken))
                assertFalse(encrypted.contains(session.refreshToken))
            }
            WindowsSessionStorage(directory).use { storage ->
                val restored = assertNotNull(storage.read())
                assertEquals(session.accessToken, restored.accessToken)
                assertEquals(session.refreshToken, restored.refreshToken)
                assertEquals(session.tokenType, restored.tokenType)
                assertEquals(session.accessTokenExpiresAt, restored.accessTokenExpiresAt)
                assertEquals(session.refreshTokenExpiresAt, restored.refreshTokenExpiresAt)
                storage.clear()
                assertNull(storage.read())
                assertFalse(Files.exists(file))
            }
        } finally {
            Files.deleteIfExists(file)
            Files.deleteIfExists(directory.resolve("session.lock"))
            Files.deleteIfExists(directory)
        }
    }
}
