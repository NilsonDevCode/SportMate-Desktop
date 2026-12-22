package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.repository.MunicipalAuthRepositoryImpl
import com.sportmate.desktop.domain.model.MunicipalAccessStateEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.MunicipalChallengeBo
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer

class MunicipalAuthApiTest {
    @Test fun loginReturnsRestrictedChallenge() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""{"challengeToken":"synthetic","expiresAt":"2030-01-01T00:00:00Z","state":"PASSWORD_CHANGE_REQUIRED"}"""))
            NetworkClient(server.url("/").toString()).use { client ->
                val repository = MunicipalAuthRepositoryImpl(client.create(MunicipalAuthApi::class.java), NetworkExecutor(client.json))
                val result = assertIs<NetworkResult.Success<MunicipalChallengeBo>>(repository.login("demo@example.invalid", "Example123!"))
                assertEquals(MunicipalAccessStateEnum.PASSWORD_CHANGE_REQUIRED, result.value.state)
                assertEquals("/api/v1/auth/municipal/login", server.takeRequest().path)
            }
        }
    }

    @Test fun passwordChangeReturnsNextChallenge() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""{"challengeToken":"next","expiresAt":"2030-01-01T00:00:00Z","state":"MFA_ENROLLMENT_REQUIRED"}"""))
            NetworkClient(server.url("/").toString()).use { client ->
                val repository = MunicipalAuthRepositoryImpl(client.create(MunicipalAuthApi::class.java), NetworkExecutor(client.json))
                val result = assertIs<NetworkResult.Success<MunicipalChallengeBo>>(repository.changeInitialPassword("old", "Example123!", "Example123!"))
                assertEquals("next", result.value.challengeToken)
                assertEquals("/api/v1/auth/municipal/change-initial-password", server.takeRequest().path)
            }
        }
    }

    @Test fun rejectsUnauthorizedLogin() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setResponseCode(401))
            NetworkClient(server.url("/").toString()).use { client ->
                val repository = MunicipalAuthRepositoryImpl(client.create(MunicipalAuthApi::class.java), NetworkExecutor(client.json))
                assertEquals(NetworkFailureEnum.UNAUTHENTICATED, assertIs<NetworkResult.Failure>(repository.login("demo@example.invalid", "wrong")).kind)
            }
        }
    }
}
