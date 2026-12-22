package com.sportmate.desktop.data.remote

import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import retrofit2.Response

internal class NetworkNoContentTest {
    @Test
    fun accepts204ForPasswordChange() = runTest {
        val executor = NetworkExecutor(Json)
        assertEquals(NetworkResult.Success(Unit), executor.executeNoContent { Response.success<Void>(204, null) })
    }

    @Test
    fun rejectsUnexpectedSuccessStatus() = runTest {
        val executor = NetworkExecutor(Json)
        val result = executor.executeNoContent { Response.success<Void>(200, null) }
        assertEquals(NetworkFailureEnum.INVALID_RESPONSE, assertIs<NetworkResult.Failure>(result).kind)
    }
}
