package com.sportmate.desktop.data.repository

import com.sportmate.desktop.data.remote.AuthenticatedRequestExecutor
import com.sportmate.desktop.data.remote.EventApi
import com.sportmate.desktop.data.remote.NetworkClient
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.data.remote.SportApi
import com.sportmate.desktop.domain.model.AuthSessionBo
import com.sportmate.desktop.domain.model.EventBo
import com.sportmate.desktop.domain.model.EventDraftBo
import com.sportmate.desktop.domain.model.EventFilterBo
import com.sportmate.desktop.domain.model.EventHistoryScopeEnum
import com.sportmate.desktop.domain.model.EventPageBo
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.model.MunicipalManagementScopeEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.PageRequestBo
import com.sportmate.desktop.domain.model.ParticipantPageBo
import com.sportmate.desktop.domain.model.RegistrationStatusEnum
import com.sportmate.desktop.domain.model.SportBo
import com.sportmate.desktop.domain.model.SportCategoryEnum
import com.sportmate.desktop.domain.repository.MunicipalSessionRepository
import com.sportmate.desktop.domain.repository.SessionStorage
import com.sportmate.desktop.domain.usecase.MunicipalSessionCoordinator
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest

class MunicipalEventRepositoryTest {
    private val now = Instant.parse("2030-01-01T00:00:00Z")
    private val startsAt = Instant.parse("2030-01-20T16:00:00Z")
    private val endsAt = Instant.parse("2030-01-20T18:00:00Z")
    private val eventId = "00000000-0000-4000-8000-000000000001"
    private val townHallId = "00000000-0000-4000-8000-000000000002"
    private val municipalContext = MunicipalContextBo(
        townHallId, 3065L, "Demo", "Demo", MunicipalManagementScopeEnum.MUNICIPALITY, null, emptyList(),
    )

    private fun session(access: String, refresh: String) =
        AuthSessionBo(access, refresh, "Bearer", now.plusSeconds(900), now.plusSeconds(3600))

    private class Storage : SessionStorage {
        var value: AuthSessionBo? = null
        override suspend fun read() = value
        override suspend fun write(session: AuthSessionBo) { value = session }
        override suspend fun clear() { value = null }
    }

    private inner class Remote : MunicipalSessionRepository {
        var rotations = 0
        override suspend fun refresh(token: String): NetworkResult<AuthSessionBo> {
            rotations++
            return NetworkResult.Success(session("new-access", "new-refresh"))
        }
        override suspend fun context(token: String) = NetworkResult.Success(municipalContext)
        override suspend fun logout(token: String) = true
    }

    private class Fixture(
        val server: MockWebServer,
        val events: EventRepositoryImpl,
        val sports: SportRepositoryImpl,
        val storage: Storage,
        val remote: Remote,
    )

    private suspend fun withFixture(block: suspend (Fixture) -> Unit) {
        MockWebServer().use { server ->
            NetworkClient(server.url("/").toString()).use { client ->
                val storage = Storage()
                val remote = Remote()
                val coordinator = MunicipalSessionCoordinator(storage, remote, Clock.fixed(now, ZoneOffset.UTC))
                assertIs<NetworkResult.Success<MunicipalContextBo>>(coordinator.start(session("old-access", "old-refresh")))
                val requests = AuthenticatedRequestExecutor(coordinator, NetworkExecutor(client.json))
                val events = EventRepositoryImpl(client.create(EventApi::class.java), requests)
                val sports = SportRepositoryImpl(client.create(SportApi::class.java), requests)
                block(Fixture(server, events, sports, storage, remote))
            }
        }
    }

    private fun eventJson(status: String = "PUBLISHED", zone: String = "Europe/Madrid") = """
        {
          "id":"$eventId","organizerType":"MUNICIPAL","organizerUserId":null,
          "townHallId":"$townHallId","organizerName":"Demo","sportId":1,
          "municipalityId":3065,"localityId":3065000400,
          "location":{"municipalityName":"Demo","localityName":"Demo","zoneId":"$zone"},
          "title":"Demo event","description":"Demo description",
          "mapsUrl":"https://www.google.com/maps/search/?api=1&query=Demo",
          "capacity":10,"occupiedPlaces":2,"availablePlaces":8,
          "startsAt":"$startsAt","endsAt":"$endsAt","status":"$status","revision":4,"cancellationReason":null
        }
    """.trimIndent()

    private fun pageJson() = """{"events":[${eventJson()}],"page":0,"totalPages":1,"totalElements":1}"""

    private fun draft(reason: String? = null) = EventDraftBo(
        sportId = 1L,
        municipalityId = 3065L,
        localityId = 3065000400L,
        title = "Demo event",
        description = "Demo description",
        mapsUrl = "https://www.google.com/maps/search/?api=1&query=Demo",
        capacity = 10,
        startsAt = startsAt,
        endsAt = endsAt,
        changeReason = reason,
    )

    private fun MockWebServer.reply(body: String, status: Int = 200) {
        enqueue(MockResponse().setResponseCode(status).setHeader("Content-Type", "application/json").setBody(body))
    }

    private fun MockWebServer.request(): RecordedRequest = requireNotNull(takeRequest(5, TimeUnit.SECONDS))

    @Test
    fun loadsAuthenticatedSportsCatalogue() = runTest {
        withFixture { fixture ->
            fixture.server.reply("""[{"id":1,"code":"DEMO","name":"Demo","category":"TEAM_SPORTS","categoryName":"Equipo"}]""")
            val result = assertIs<NetworkResult.Success<List<SportBo>>>(fixture.sports.sports())
            assertEquals(SportCategoryEnum.TEAM_SPORTS, result.value.single().category)
            val request = fixture.server.request()
            assertEquals("GET", request.method)
            assertEquals("/api/v1/sports", request.path)
            assertEquals("Bearer old-access", request.getHeader("Authorization"))
        }
    }

    @Test
    fun searchesMunicipalEventsWithContractFilters() = runTest {
        withFixture { fixture ->
            fixture.server.reply(pageJson())
            val filter = EventFilterBo(
                municipalityId = 3065L, localityId = 3065000400L, sportId = 1L,
                category = SportCategoryEnum.TEAM_SPORTS, from = now, to = startsAt,
                availableOnly = true, text = "Demo & test",
            )
            val result = assertIs<NetworkResult.Success<EventPageBo>>(fixture.events.events(filter, PageRequestBo(size = 25)))
            assertEquals(1L, result.value.totalElements)
            assertEquals(eventId, result.value.events.single().id)
            val request = fixture.server.request()
            val url = requireNotNull(request.requestUrl)
            assertEquals("/api/v1/events", url.encodedPath)
            assertEquals("MUNICIPAL", url.queryParameter("organizerType"))
            assertEquals("3065", url.queryParameter("municipalityId"))
            assertEquals("3065000400", url.queryParameter("localityId"))
            assertEquals("1", url.queryParameter("sportId"))
            assertEquals("TEAM_SPORTS", url.queryParameter("category"))
            assertEquals(now.toString(), url.queryParameter("from"))
            assertEquals(startsAt.toString(), url.queryParameter("to"))
            assertEquals("true", url.queryParameter("availableOnly"))
            assertEquals("Demo & test", url.queryParameter("text"))
            assertEquals("0", url.queryParameter("page"))
            assertEquals("25", url.queryParameter("size"))
            assertEquals("Bearer old-access", request.getHeader("Authorization"))
        }
    }

    @Test
    fun usesOwnEventsEndpoint() = runTest {
        withFixture { fixture ->
            fixture.server.reply("""{"events":[],"page":1,"totalPages":2,"totalElements":50}""")
            val result = assertIs<NetworkResult.Success<EventPageBo>>(fixture.events.myEvents(PageRequestBo(page = 1, size = 25)))
            assertEquals(1, result.value.page)
            val url = requireNotNull(fixture.server.request().requestUrl)
            assertEquals("/api/v1/events/mine", url.encodedPath)
            assertEquals("1", url.queryParameter("page"))
            assertEquals("25", url.queryParameter("size"))
        }
    }

    @Test
    fun mapsEventDetailTimeZoneAndCapacity() = runTest {
        withFixture { fixture ->
            fixture.server.reply(eventJson())
            val result = assertIs<NetworkResult.Success<EventBo>>(fixture.events.detail(eventId)).value
            assertEquals(startsAt, result.startsAt)
            assertEquals("Europe/Madrid", result.location.zoneId.id)
            assertEquals(8L, result.availablePlaces)
            assertEquals(4L, result.revision)
            assertEquals(EventStatusEnum.PUBLISHED, result.status)
            assertEquals("/api/v1/events/$eventId", fixture.server.request().path)
        }
    }

    @Test
    fun readsParticipantsFromItemsWrapper() = runTest {
        withFixture { fixture ->
            fixture.server.reply("""{"items":[{"registrationId":"00000000-0000-4000-8000-000000000003","userId":"00000000-0000-4000-8000-000000000004","firstName":"Demo","lastName":"Test","status":"PENDING_RECONFIRMATION"}],"page":0,"totalPages":1,"totalElements":1}""")
            val result = assertIs<NetworkResult.Success<ParticipantPageBo>>(fixture.events.participants(eventId, PageRequestBo())).value
            assertEquals(RegistrationStatusEnum.PENDING_RECONFIRMATION, result.items.single().status)
            val url = requireNotNull(fixture.server.request().requestUrl)
            assertEquals("/api/v1/events/$eventId/participants", url.encodedPath)
            assertEquals("0", url.queryParameter("page"))
            assertEquals("50", url.queryParameter("size"))
        }
    }

    @Test
    fun createsWithoutSendingOrganizerIdentity() = runTest {
        withFixture { fixture ->
            fixture.server.reply(eventJson(), 201)
            assertIs<NetworkResult.Success<EventBo>>(fixture.events.create(draft()))
            val request = fixture.server.request()
            val body = Json.parseToJsonElement(request.body.readUtf8()).jsonObject
            assertEquals("POST", request.method)
            assertEquals("/api/v1/events", request.path)
            assertEquals("1", body.getValue("sportId").jsonPrimitive.content)
            assertEquals("3065", body.getValue("municipalityId").jsonPrimitive.content)
            assertEquals("3065000400", body.getValue("localityId").jsonPrimitive.content)
            assertEquals(startsAt.toString(), body.getValue("startsAt").jsonPrimitive.content)
            assertEquals(endsAt.toString(), body.getValue("endsAt").jsonPrimitive.content)
            assertFalse(body.containsKey("organizerType"))
            assertFalse(body.containsKey("organizerUserId"))
            assertFalse(body.containsKey("townHallId"))
            assertFalse(body.containsKey("role"))
            assertFalse(body.containsKey("changeReason"))
        }
    }

    @Test
    fun updatesUsingRevisionAndReschedulingReason() = runTest {
        withFixture { fixture ->
            fixture.server.reply(eventJson())
            assertIs<NetworkResult.Success<EventBo>>(fixture.events.update(eventId, 3L, draft("Weather change")))
            val request = fixture.server.request()
            val url = requireNotNull(request.requestUrl)
            val body = Json.parseToJsonElement(request.body.readUtf8()).jsonObject
            assertEquals("PUT", request.method)
            assertEquals("/api/v1/events/$eventId", url.encodedPath)
            assertEquals("3", url.queryParameter("revision"))
            assertEquals("Weather change", body.getValue("changeReason").jsonPrimitive.content)
        }
    }

    @Test
    fun cancelsWithRequiredReason() = runTest {
        withFixture { fixture ->
            fixture.server.reply(eventJson(status = "CANCELLED"))
            val result = assertIs<NetworkResult.Success<EventBo>>(fixture.events.cancel(eventId, "Weather warning"))
            assertEquals(EventStatusEnum.CANCELLED, result.value.status)
            val request = fixture.server.request()
            val body = Json.parseToJsonElement(request.body.readUtf8()).jsonObject
            assertEquals("POST", request.method)
            assertEquals("/api/v1/events/$eventId/cancellation", request.path)
            assertEquals("Weather warning", body.getValue("reason").jsonPrimitive.content)
        }
    }

    @Test
    fun preservesConflictAndDoesNotRepeatMutation() = runTest {
        withFixture { fixture ->
            fixture.server.reply("""{"status":409,"code":"DEMO_CONFLICT","message":"Demo","invalidFields":[]}""", 409)
            val result = assertIs<NetworkResult.Failure>(fixture.events.update(eventId, 3L, draft()))
            assertEquals(NetworkFailureEnum.CONFLICT, result.kind)
            assertEquals("DEMO_CONFLICT", result.code)
            assertEquals(1, fixture.server.requestCount)
        }
    }

    @Test
    fun mapsInvalidZoneToInvalidResponseWithoutLosingSession() = runTest {
        withFixture { fixture ->
            fixture.server.reply(eventJson(zone = "Invalid/Zone"))
            val result = assertIs<NetworkResult.Failure>(fixture.events.detail(eventId))
            assertEquals(NetworkFailureEnum.INVALID_RESPONSE, result.kind)
            assertEquals("old-access", fixture.storage.value?.accessToken)
        }
    }

    @Test
    fun retriesUnauthorizedReadWithRotatedBearerHeader() = runTest {
        withFixture { fixture ->
            fixture.server.reply("{}", 401)
            fixture.server.reply(eventJson())
            assertIs<NetworkResult.Success<EventBo>>(fixture.events.detail(eventId))
            assertEquals("Bearer old-access", fixture.server.request().getHeader("Authorization"))
            assertEquals("Bearer new-access", fixture.server.request().getHeader("Authorization"))
            assertEquals(1, fixture.remote.rotations)
            assertEquals("new-refresh", fixture.storage.value?.refreshToken)
        }
    }

    @Test
    fun unauthorizedCreateDoesNotRepeatPost() = runTest {
        withFixture { fixture ->
            fixture.server.reply("{}", 401)
            val result = assertIs<NetworkResult.Failure>(fixture.events.create(draft()))
            assertEquals(NetworkFailureEnum.UNAUTHENTICATED, result.kind)
            assertEquals(1, fixture.server.requestCount)
            assertEquals(0, fixture.remote.rotations)
            assertNull(fixture.storage.value)
        }
    }

    @Test
    fun historyUsesDedicatedEndpointAndServerPagination() = runTest {
        withFixture { fixture ->
            fixture.server.reply("""{"events":[${eventJson(status = "COMPLETED")}],"page":1,"totalPages":2,"totalElements":51}""")
            val result = assertIs<NetworkResult.Success<EventPageBo>>(fixture.events.history(
                EventFilterBo(municipalityId = 3065L, localityId = 3065000400L,
                    sportId = 1L, text = "Demo", from = now, to = endsAt,
                    status = EventStatusEnum.COMPLETED, descending = true),
                PageRequestBo(page = 1),
            )).value
            val url = requireNotNull(fixture.server.request().requestUrl)
            assertEquals("/api/v1/events/history", url.encodedPath)
            assertEquals("COMPLETED", url.queryParameter("status"))
            assertEquals("true", url.queryParameter("descending"))
            assertEquals("3065000400", url.queryParameter("localityId"))
            assertEquals(now.toString(), url.queryParameter("from"))
            assertEquals(endsAt.toString(), url.queryParameter("to"))
            assertEquals("1", url.queryParameter("page"))
            assertEquals(51L, result.totalElements)
        }
    }

    @Test
    fun historicalDeletionEndpointsUseCorrectVerbsAndPayloads() = runTest {
        withFixture { fixture ->
            fixture.server.enqueue(MockResponse().setResponseCode(204))
            assertIs<NetworkResult.Success<Unit>>(fixture.events.deleteHistoricalEvent(eventId))
            val single = fixture.server.request()
            assertEquals("DELETE", single.method)
            assertEquals("/api/v1/events/$eventId", single.path)
            fixture.server.enqueue(MockResponse().setResponseCode(204))
            assertIs<NetworkResult.Success<Unit>>(fixture.events.deleteHistoricalEvents(listOf(eventId)))
            val bulk = fixture.server.request()
            assertEquals("POST", bulk.method)
            assertEquals("/api/v1/events/history/bulk-delete", bulk.path)
            assertEquals(eventId, Json.parseToJsonElement(bulk.body.readUtf8()).jsonObject
                .getValue("eventIds").jsonArray.single().jsonPrimitive.content)
            fixture.server.enqueue(MockResponse().setResponseCode(204))
            assertIs<NetworkResult.Success<Unit>>(fixture.events.clearHistory(EventHistoryScopeEnum.ALL))
            val clear = fixture.server.request()
            assertEquals("POST", clear.method)
            assertEquals("/api/v1/events/history/clear", clear.path)
            val body = Json.parseToJsonElement(clear.body.readUtf8()).jsonObject
            assertEquals(setOf("scope"), body.keys)
            assertEquals("ALL", body.getValue("scope").jsonPrimitive.content)
            assertEquals(3, fixture.server.requestCount)
        }
    }
}
