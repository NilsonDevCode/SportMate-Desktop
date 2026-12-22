package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.repository.MunicipalMfaRepositoryImpl
import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.NetworkResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer

class MunicipalMfaApiTest {
    @Test fun enrollmentReturnsUri() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""{"otpAuthUri":"otpauth://totp/Test?secret=JBSWY3DPEHPK3PXP"}"""))
            NetworkClient(server.url("/").toString()).use { client ->
                val repository = MunicipalMfaRepositoryImpl(client.create(MunicipalAuthApi::class.java), NetworkExecutor(client.json))
                assertIs<NetworkResult.Success<String>>(repository.enroll("synthetic"))
                assertEquals("/api/v1/auth/municipal/mfa/enrollment", server.takeRequest().path)
            }
        }
    }

    @Test fun verificationReturnsSession() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""{"accessToken":"synthetic-access","refreshToken":"synthetic-refresh","tokenType":"Bearer","accessTokenExpiresAt":"2030-01-01T00:15:00Z","refreshTokenExpiresAt":"2030-01-30T00:00:00Z"}"""))
            NetworkClient(server.url("/").toString()).use { client ->
                val repository = MunicipalMfaRepositoryImpl(client.create(MunicipalAuthApi::class.java), NetworkExecutor(client.json))
                val result = assertIs<NetworkResult.Success<AuthSessionBo>>(repository.verify("synthetic", "012345"))
                assertEquals("synthetic-refresh", result.value.refreshToken)
                assertEquals("/api/v1/auth/municipal/mfa/verify", server.takeRequest().path)
            }
        }
    }
}
