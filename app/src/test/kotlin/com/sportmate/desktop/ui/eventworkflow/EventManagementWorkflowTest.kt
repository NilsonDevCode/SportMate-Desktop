package com.sportmate.desktop.ui.eventworkflow

import androidx.lifecycle.viewModelScope
import com.sportmate.desktop.domain.model.EventDraftIssueEnum
import com.sportmate.desktop.domain.model.EventStatusEnum
import com.sportmate.desktop.domain.model.NetworkFailureEnum
import com.sportmate.desktop.domain.model.NetworkResult
import com.sportmate.desktop.domain.model.RegistrationStatusEnum
import com.sportmate.desktop.domain.usecase.CancelEventUseCase
import com.sportmate.desktop.domain.usecase.CreateEventUseCase
import com.sportmate.desktop.domain.usecase.GetEventDetailUseCase
import com.sportmate.desktop.domain.usecase.GetEventParticipantsUseCase
import com.sportmate.desktop.domain.usecase.UpdateEventUseCase
import com.sportmate.desktop.ui.eventdetail.EventDetailAction
import com.sportmate.desktop.ui.eventdetail.EventDetailViewModel
import com.sportmate.desktop.ui.eventeditor.EventEditorAction
import com.sportmate.desktop.ui.eventeditor.EventEditorViewModel
import java.time.Clock
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class EventManagementWorkflowTest {
    private val fixture = EventWorkflowFixture
    private val clock = Clock.fixed(fixture.now, ZoneOffset.UTC)

    private fun editor(repository: EventWorkflowRepository) = EventEditorViewModel(
        fixture.context, CreateEventUseCase(repository), UpdateEventUseCase(repository), GetEventDetailUseCase(repository), clock,
    )

    private fun detail(repository: EventWorkflowRepository) = EventDetailViewModel(
        fixture.context, GetEventDetailUseCase(repository), GetEventParticipantsUseCase(repository), CancelEventUseCase(repository),
    )

    private fun populateCreation(viewModel: EventEditorViewModel) {
        viewModel.open()
        listOf(
            EventEditorAction.TitleChanged("Jornada municipal"),
            EventEditorAction.DescriptionChanged("Actividad de prueba"),
            EventEditorAction.MapsChanged(EventWorkflowFixture.MAPS_URL),
            EventEditorAction.CapacityChanged("10"),
            EventEditorAction.SportChanged(fixture.sport.id),
            EventEditorAction.LocalityChanged(fixture.locality.id),
            EventEditorAction.DateChanged(LocalDate.of(2030, 1, 20)),
            EventEditorAction.TimeChanged(LocalTime.of(17, 0)),
            EventEditorAction.ZoneChanged(fixture.zone),
        ).forEach { viewModel.onAction(it, fixture.sports) }
    }

    @Test
    fun confirmedCreateDetailPaginationAndCancelUseAuthoritativeResults() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = EventWorkflowRepository()
        val editor = editor(repository)
        val detail = detail(repository)
        try {
            populateCreation(editor)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            assertTrue(editor.uiState.value.isConfirmingSave)
            assertEquals(0, repository.creations)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            val event = assertNotNull(editor.uiState.value.savedEvent)
            assertEquals(1, repository.creations)
            assertEquals(0L, event.occupiedPlaces)
            assertEquals(fixture.existing.startsAt, repository.lastDraft?.startsAt)
            detail.open(event.id, saved = true)
            runCurrent()
            assertEquals(event.id, detail.uiState.value.event?.id)
            assertEquals(listOf(0), repository.participantRequests)
            detail.onAction(EventDetailAction.NextPage)
            runCurrent()
            assertEquals(1, detail.uiState.value.participants?.page)
            detail.onAction(EventDetailAction.RequestCancellation)
            detail.onAction(EventDetailAction.ConfirmCancellation)
            assertTrue(detail.uiState.value.isCancellationReasonInvalid)
            assertEquals(0, repository.cancellations)
            detail.onAction(EventDetailAction.CancellationReasonChanged("  Aviso meteorológico  "))
            detail.onAction(EventDetailAction.ConfirmCancellation)
            detail.onAction(EventDetailAction.ConfirmCancellation)
            runCurrent()
            assertEquals(1, repository.cancellations)
            assertEquals("Aviso meteorológico", repository.lastReason)
            assertEquals(EventStatusEnum.CANCELLED, detail.uiState.value.event?.status)
            assertEquals(RegistrationStatusEnum.CANCELLED, detail.uiState.value.participants?.items?.single()?.status)
            assertTrue(detail.uiState.value.listRefreshRequired)
            assertFalse(detail.uiState.value.canManage)
        } finally {
            editor.viewModelScope.cancel()
            detail.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }

    @Test
    fun concurrentEditReloadsLatestAndRequiresExplicitRebaseAndReschedulingReason() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = EventWorkflowRepository()
        val editor = editor(repository)
        try {
            editor.open(fixture.existing)
            editor.onAction(EventEditorAction.TitleChanged("Mi modificación"), fixture.sports)
            repository.current = fixture.existing.copy(revision = 5L, title = "Cambio de otro administrador")
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            val conflict = editor.uiState.value
            assertTrue(conflict.conflict)
            assertEquals("Mi modificación", conflict.input?.title)
            assertEquals("Cambio de otro administrador", conflict.latestVersion?.title)
            assertEquals(listOf(4L), repository.revisions)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            assertEquals(listOf(4L), repository.revisions)
            editor.onAction(EventEditorAction.UseLatestVersion, fixture.sports)
            assertEquals("Cambio de otro administrador", editor.uiState.value.input?.title)
            editor.onAction(EventEditorAction.TimeChanged(LocalTime.of(18, 0)), fixture.sports)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            assertTrue(EventDraftIssueEnum.CHANGE_REASON in editor.uiState.value.issues)
            editor.onAction(EventEditorAction.ReasonChanged("Cambio meteorológico"), fixture.sports)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            assertEquals(listOf(4L, 5L), repository.revisions)
            assertEquals("Cambio meteorológico", repository.lastDraft?.changeReason)
            assertEquals(6L, editor.uiState.value.savedEvent?.revision)
        } finally {
            editor.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }

    @Test
    fun uncertainCreationCannotBeReplayedAndUncertainCancellationIsReconciledByReading() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = EventWorkflowRepository()
        val editor = editor(repository)
        val detail = detail(repository)
        try {
            repository.nextCreateFailure = NetworkResult.Failure(NetworkFailureEnum.TIMEOUT)
            populateCreation(editor)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            assertTrue(editor.uiState.value.isUncertain)
            assertNull(editor.uiState.value.savedEvent)
            editor.onAction(EventEditorAction.RequestSave, fixture.sports)
            editor.onAction(EventEditorAction.ConfirmSave, fixture.sports)
            runCurrent()
            assertEquals(1, repository.creations)
            detail.open(fixture.existing.id)
            runCurrent()
            repository.nextCancelFailure = NetworkResult.Failure(NetworkFailureEnum.TIMEOUT)
            detail.onAction(EventDetailAction.RequestCancellation)
            detail.onAction(EventDetailAction.CancellationReasonChanged("Cambio de planificación"))
            detail.onAction(EventDetailAction.ConfirmCancellation)
            runCurrent()
            assertEquals(1, repository.cancellations)
            assertTrue(repository.reads >= 2)
            assertEquals(EventStatusEnum.CANCELLED, detail.uiState.value.event?.status)
            assertFalse(detail.uiState.value.isCancellationUncertain)
            assertTrue(detail.uiState.value.wasCancelled)
        } finally {
            editor.viewModelScope.cancel()
            detail.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }

    @Test
    fun foreignMunicipalEventDoesNotExposeParticipantsOrManagementActions() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repository = EventWorkflowRepository(fixture.existing.copy(townHallId = "foreign-hall"))
        val detail = detail(repository)
        try {
            detail.open(repository.current.id)
            runCurrent()
            assertNull(detail.uiState.value.event)
            assertEquals(NetworkFailureEnum.INVALID_RESPONSE, detail.uiState.value.failure?.kind)
            assertTrue(repository.participantRequests.isEmpty())
            assertFalse(detail.uiState.value.canManage)
            detail.onAction(EventDetailAction.RequestCancellation)
            detail.onAction(EventDetailAction.ConfirmCancellation)
            assertEquals(0, repository.cancellations)
        } finally {
            detail.viewModelScope.cancel()
            runCurrent()
            Dispatchers.resetMain()
        }
    }
}
