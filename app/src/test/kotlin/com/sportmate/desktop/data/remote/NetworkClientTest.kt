package com.sportmate.desktop.data.remote

import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertFailsWith
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer

class NetworkClientTest {
    @Test
    fun readsCountriesUsingContract() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""[{"id":1,"code":"ES","name":"Espana","extra":true}]"""))
            val client = NetworkClient(server.url("/").toString())
            val result = NetworkExecutor(client.json).execute { client.create(GeographyApi::class.java).countries() }
            assertIs<NetworkResult.Success<List<com.sportmate.desktop.data.dto.GeographyOptionDto>>>(result)
            assertEquals("ES", result.value.single().code)
            assertEquals("/api/v1/geography/countries", server.takeRequest().path)
        }
    }

    @Test
    fun mapsThrottlingAndRetryAfter() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setResponseCode(429).setHeader("Retry-After", "30")
                .setBody("""{"status":429,"code":"LIMIT","message":"example","invalidFields":[]}"""))
            val client = NetworkClient(server.url("/").toString())
            val result = NetworkExecutor(client.json).execute { client.create(GeographyApi::class.java).countries() }
            val failure = assertIs<NetworkResult.Failure>(result)
            assertEquals(NetworkFailureEnum.THROTTLED, failure.kind)
            assertEquals("30", failure.retryAfter)
            assertEquals("LIMIT", failure.code)
        }
    }

    @Test
    fun handlesNonJsonError() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setResponseCode(503).setBody("Unavailable"))
            val client = NetworkClient(server.url("/").toString())
            val result = NetworkExecutor(client.json).execute { client.create(GeographyApi::class.java).countries() }
            assertEquals(NetworkFailureEnum.SERVER, assertIs<NetworkResult.Failure>(result).kind)
        }
    }

    @Test
    fun propagatesCancellation() = runTest {
        assertFailsWith<CancellationException> {
            NetworkExecutor(NetworkClient().json).execute<String> { throw CancellationException() }
        }
    }
}
