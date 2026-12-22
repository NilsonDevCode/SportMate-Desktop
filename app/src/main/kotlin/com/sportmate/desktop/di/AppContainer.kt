package com.sportmate.desktop.di

import com.sportmate.desktop.data.remote.MunicipalAuthApi
import com.sportmate.desktop.data.remote.NetworkClient
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.data.repository.InMemoryThemePreferenceRepository
import com.sportmate.desktop.data.repository.MunicipalAuthRepositoryImpl
import com.sportmate.desktop.data.repository.MunicipalMfaRepositoryImpl
import com.sportmate.desktop.domain.usecase.EnrollMunicipalMfaUseCase
import com.sportmate.desktop.domain.usecase.VerifyMunicipalMfaUseCase
import com.sportmate.desktop.domain.usecase.LogoutMunicipalUseCase
import com.sportmate.desktop.domain.usecase.ChangeInitialPasswordUseCase
import com.sportmate.desktop.domain.usecase.LoginMunicipalUseCase
import com.sportmate.desktop.domain.usecase.ObserveThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.SetThemePreferenceUseCase
import com.sportmate.desktop.ui.AppViewModel
import com.sportmate.desktop.ui.login.MunicipalAuthViewModel

internal class AppContainer : AutoCloseable {
    private val themePreferenceRepository = InMemoryThemePreferenceRepository()
    private val network = NetworkClient()
    private val authRepository = MunicipalAuthRepositoryImpl(network.create(MunicipalAuthApi::class.java), NetworkExecutor(network.json))

    private val mfaRepository = MunicipalMfaRepositoryImpl(network.create(MunicipalAuthApi::class.java), NetworkExecutor(network.json))

    private val storage = com.sportmate.desktop.data.local.WindowsSessionStorage()
    private val coordinator = com.sportmate.desktop.domain.usecase.MunicipalSessionCoordinator(
        storage,
        com.sportmate.desktop.data.repository.MunicipalSessionRepositoryImpl(network.create(com.sportmate.desktop.data.remote.SessionApi::class.java), NetworkExecutor(network.json), mfaRepository),
    )

    fun createAppViewModel(): AppViewModel = AppViewModel(
        observeThemePreference = ObserveThemePreferenceUseCase(themePreferenceRepository),
        setThemePreference = SetThemePreferenceUseCase(themePreferenceRepository),
    )

    fun createMunicipalAuthViewModel() = MunicipalAuthViewModel(LoginMunicipalUseCase(authRepository), ChangeInitialPasswordUseCase(authRepository), EnrollMunicipalMfaUseCase(mfaRepository), VerifyMunicipalMfaUseCase(mfaRepository), LogoutMunicipalUseCase(mfaRepository), coordinator)

    override fun close() { try { network.close() } finally { storage.close() } }
}
