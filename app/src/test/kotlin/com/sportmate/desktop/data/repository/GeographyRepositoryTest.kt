package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.remote.GeographyApi
import com.sportmate.desktop.data.remote.NetworkClient
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.domain.model.GeographyOptionBo
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.GetCountriesUseCase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer

class GeographyRepositoryTest {
    @Test
    fun mapsCountryToDomain() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody("""[{"id":1,"code":"ES","name":"Espana"}]"""))
            val result = useCase(server).invoke()
            assertEquals(NetworkResult.Success(listOf(GeographyOptionBo(1, "ES", "Espana"))), result)
            assertEquals("/api/v1/geography/countries", server.takeRequest().path)
        }
    }

    @Test
    fun preservesNetworkFailure() = runTest {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setResponseCode(503))
            val result = assertIs<NetworkResult.Failure>(useCase(server).invoke())
            assertEquals(NetworkFailureEnum.SERVER, result.kind)
        }
    }

    private fun useCase(server: MockWebServer): GetCountriesUseCase {
        val client = NetworkClient(server.url("/").toString())
        return GetCountriesUseCase(GeographyRepositoryImpl(client.create(GeographyApi::class.java), NetworkExecutor(client.json)))
    }
}
