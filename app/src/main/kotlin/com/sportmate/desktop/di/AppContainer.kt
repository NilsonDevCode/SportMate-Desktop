package com.sportmate.desktop.di

import com.sportmate.desktop.data.local.WindowsSessionStorage
import com.sportmate.desktop.data.remote.AuthenticatedRequestExecutor
import com.sportmate.desktop.data.remote.EventApi
import com.sportmate.desktop.data.remote.MunicipalAuthApi
import com.sportmate.desktop.data.remote.MunicipalProfileApi
import com.sportmate.desktop.data.remote.NetworkClient
import com.sportmate.desktop.data.remote.NetworkExecutor
import com.sportmate.desktop.data.remote.SessionApi
import com.sportmate.desktop.data.remote.SportApi
import com.sportmate.desktop.data.repository.EventRepositoryImpl
import com.sportmate.desktop.data.repository.MunicipalAuthRepositoryImpl
import com.sportmate.desktop.data.repository.MunicipalMfaRepositoryImpl
import com.sportmate.desktop.data.repository.MunicipalProfileRepositoryImpl
import com.sportmate.desktop.data.repository.MunicipalSessionRepositoryImpl
import com.sportmate.desktop.data.repository.PersistentThemePreferenceRepository
import com.sportmate.desktop.data.repository.SportRepositoryImpl
import com.sportmate.desktop.domain.model.MunicipalContextBo
import com.sportmate.desktop.domain.usecase.CancelEventUseCase
import com.sportmate.desktop.domain.usecase.GetActiveEventParticipantsUseCase
import com.sportmate.desktop.domain.usecase.ExpelEventParticipantUseCase
import com.sportmate.desktop.domain.usecase.ChangeAccountPasswordUseCase
import com.sportmate.desktop.domain.usecase.ChangeInitialPasswordUseCase
import com.sportmate.desktop.domain.usecase.CreateEventUseCase
import com.sportmate.desktop.domain.usecase.EnrollMunicipalMfaUseCase
import com.sportmate.desktop.domain.usecase.GetEventDetailUseCase
import com.sportmate.desktop.domain.usecase.GetEventParticipantsUseCase
import com.sportmate.desktop.domain.usecase.DeleteEventHistoryUseCase
import com.sportmate.desktop.domain.usecase.GetEventHistoryUseCase
import com.sportmate.desktop.domain.usecase.GetEventsUseCase
import com.sportmate.desktop.domain.usecase.GetMunicipalProfileUseCase
import com.sportmate.desktop.domain.usecase.GetMyEventsUseCase
import com.sportmate.desktop.domain.usecase.GetSportsUseCase
import com.sportmate.desktop.domain.usecase.GetUpcomingMunicipalEventsUseCase
import com.sportmate.desktop.domain.usecase.LoginMunicipalUseCase
import com.sportmate.desktop.domain.usecase.LogoutMunicipalUseCase
import com.sportmate.desktop.domain.usecase.MunicipalSessionCoordinator
import com.sportmate.desktop.domain.usecase.ObserveThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.SetThemePreferenceUseCase
import com.sportmate.desktop.domain.usecase.UpdateEventUseCase
import com.sportmate.desktop.domain.usecase.VerifyMunicipalMfaUseCase
import com.sportmate.desktop.ui.AppViewModel
import com.sportmate.desktop.ui.dashboard.DashboardViewModel
import com.sportmate.desktop.ui.event.EventsViewModel
import com.sportmate.desktop.ui.eventdetail.EventDetailViewModel
import com.sportmate.desktop.ui.eventeditor.EventEditorViewModel
import com.sportmate.desktop.ui.login.MunicipalAuthViewModel
import com.sportmate.desktop.ui.profile.ProfileViewModel
import com.sportmate.desktop.ui.setting.SettingsViewModel

internal class AppContainer : AutoCloseable {
    private val themePreferenceRepository = PersistentThemePreferenceRepository()
    private val network = NetworkClient()
    private val executor = NetworkExecutor(network.json)
    private val authApi = network.create(MunicipalAuthApi::class.java)
    private val authRepository = MunicipalAuthRepositoryImpl(authApi, executor)
    private val mfaRepository = MunicipalMfaRepositoryImpl(authApi, executor)
    private val storage = WindowsSessionStorage()
    private val sessionRepository = MunicipalSessionRepositoryImpl(
        network.create(SessionApi::class.java),
        executor,
        mfaRepository,
    )
    private val coordinator = MunicipalSessionCoordinator(storage, sessionRepository)
    private val authenticatedRequests = AuthenticatedRequestExecutor(coordinator, executor)
    private val eventRepository = EventRepositoryImpl(network.create(EventApi::class.java), authenticatedRequests)
    private val sportRepository = SportRepositoryImpl(network.create(SportApi::class.java), authenticatedRequests)

    private val profileRepository = MunicipalProfileRepositoryImpl(network.create(MunicipalProfileApi::class.java), authenticatedRequests)

    fun createProfileViewModel() = ProfileViewModel(
        GetMunicipalProfileUseCase(profileRepository), ChangeAccountPasswordUseCase(profileRepository),
    )

    fun createAppViewModel(): AppViewModel = AppViewModel(
        observeThemePreference = ObserveThemePreferenceUseCase(themePreferenceRepository),
    )

    fun createSettingsViewModel() = SettingsViewModel(
        ObserveThemePreferenceUseCase(themePreferenceRepository),
        SetThemePreferenceUseCase(themePreferenceRepository),
    )

    fun createMunicipalAuthViewModel() = MunicipalAuthViewModel(
        LoginMunicipalUseCase(authRepository),
        ChangeInitialPasswordUseCase(authRepository),
        EnrollMunicipalMfaUseCase(mfaRepository),
        VerifyMunicipalMfaUseCase(mfaRepository),
        LogoutMunicipalUseCase(mfaRepository),
        coordinator,
    )

    fun createDashboardViewModel(context: MunicipalContextBo) = DashboardViewModel(
        context, GetUpcomingMunicipalEventsUseCase(createGetEventsUseCase()),
    )

    fun createEventsViewModel(context: MunicipalContextBo) = EventsViewModel(
        context = context,
        getEvents = createGetEventsUseCase(),
        getSports = createGetSportsUseCase(),
        getHistory = GetEventHistoryUseCase(eventRepository),
        deleteHistory = DeleteEventHistoryUseCase(eventRepository),
    )

    fun createEventDetailViewModel(context: MunicipalContextBo) = EventDetailViewModel(
        context = context,
        getDetail = createGetEventDetailUseCase(),
        getParticipants = GetActiveEventParticipantsUseCase(eventRepository),
        expelParticipant = ExpelEventParticipantUseCase(eventRepository),
        cancelEvent = createCancelEventUseCase(),
    )

    fun createEventEditorViewModel(context: MunicipalContextBo) = EventEditorViewModel(
        context = context,
        createEvent = createCreateEventUseCase(),
        updateEvent = createUpdateEventUseCase(),
        getDetail = createGetEventDetailUseCase(),
    )

    fun createGetSportsUseCase() = GetSportsUseCase(sportRepository)
    fun createGetEventsUseCase() = GetEventsUseCase(eventRepository)
    fun createGetMyEventsUseCase() = GetMyEventsUseCase(eventRepository)
    fun createGetEventDetailUseCase() = GetEventDetailUseCase(eventRepository)
    fun createGetEventParticipantsUseCase() = GetEventParticipantsUseCase(eventRepository)
    fun createCreateEventUseCase() = CreateEventUseCase(eventRepository)
    fun createUpdateEventUseCase() = UpdateEventUseCase(eventRepository)
    fun createCancelEventUseCase() = CancelEventUseCase(eventRepository)

    override fun close() {
        try {
            network.close()
        } finally {
            storage.close()
        }
    }
}
