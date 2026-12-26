package com.example.studytrack.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.domain.StudyProgress
import com.example.studytrack.domain.calculateWeeklyProgress
import com.example.studytrack.domain.currentWeekStartMillis
import com.example.studytrack.domain.nextWeekStartMillis
import com.example.studytrack.viewmodel.StudyGoalsViewModel
import com.example.studytrack.viewmodel.StudySessionsViewModel

@Composable
// Observa a meta e as sessões nos ViewModels, calcula o progresso e prepara os dados para o ecrã.
fun StudyGoalRoute(
    userId: String,
    subjectId: String,
    viewModel: StudyGoalsViewModel,
    sessionsViewModel: StudySessionsViewModel
) {
    val goalState by viewModel.goalState.collectAsState()
    val saveState by viewModel.saveState.collectAsState()
    val sessionsState by sessionsViewModel.sessionsState.collectAsState()

    val weekStartMillis = remember(userId, subjectId) {
        currentWeekStartMillis()
    }

    LaunchedEffect(userId, subjectId, weekStartMillis) {
        viewModel.resetSaveState()
        viewModel.loadGoal(userId, subjectId, weekStartMillis)
        sessionsViewModel.loadSessions(userId, subjectId)
    }

    val progressState: ResultWrapper<StudyProgress?> = when {
        goalState is ResultWrapper.Error -> goalState as ResultWrapper.Error
        sessionsState is ResultWrapper.Error -> sessionsState as ResultWrapper.Error

        goalState is ResultWrapper.Success &&
            sessionsState is ResultWrapper.Success -> {
            val goal = (goalState as ResultWrapper.Success).data
            val sessions = (sessionsState as ResultWrapper.Success).data

            val progress = goal?.let {
                calculateWeeklyProgress(
                    goal = it,
                    sessions = sessions,
                    weekEndMillis = nextWeekStartMillis(weekStartMillis)
                )
            }
            ResultWrapper.Success(progress)
        }

        else -> ResultWrapper.Loading
    }

    StudyGoalScreen(
        goalState = goalState,
        saveState = saveState,
        progressState = progressState,
        onRetry = {
            viewModel.loadGoal(userId, subjectId, weekStartMillis)
            sessionsViewModel.loadSessions(userId, subjectId)
        },
        onSave = { targetMinutes ->
            viewModel.saveGoal(
                userId = userId,
                subjectId = subjectId,
                targetMinutes = targetMinutes,
                weekStartMillis = weekStartMillis
            )
        }
    )
}
