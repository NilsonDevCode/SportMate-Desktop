package com.sportmate.desktop.data.remote

import com.sportmate.desktop.data.repository.GeographyRepositoryImpl
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.usecase.GetCountriesUseCase
import kotlinx.coroutines.runBlocking

private const val SUCCESS_MESSAGE = "SportMate backend connectivity verified. Countries: "
private const val FAILURE_MESSAGE = "SportMate backend connectivity failed: "
private const val EMPTY_MESSAGE = "Expected a non-empty country catalogue."

fun main() {
    runBlocking {
        NetworkClient().use { client ->
            val repository = GeographyRepositoryImpl(client.create(GeographyApi::class.java), NetworkExecutor(client.json))
            when (val result = GetCountriesUseCase(repository).invoke()) {
                is NetworkResult.Success -> {
                    check(result.value.isNotEmpty()) { EMPTY_MESSAGE }
                    println(SUCCESS_MESSAGE + result.value.size)
                }
                is NetworkResult.Failure -> error(FAILURE_MESSAGE + result.kind + " HTTP=" + result.httpStatus)
            }
        }
    }
}
