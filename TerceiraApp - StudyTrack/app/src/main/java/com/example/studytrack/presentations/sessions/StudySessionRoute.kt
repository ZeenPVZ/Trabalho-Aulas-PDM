package com.example.studytrack.presentation.sessions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.studytrack.viewmodel.StudySessionsViewModel

@Composable
// Liga o formulário de sessões ao ViewModel e encaminha a ação de guardar.
fun StudySessionRoute(
    userId: String,
    subjectId: String,
    viewModel: StudySessionsViewModel
) {
    val addState by viewModel.addState.collectAsState()

    LaunchedEffect(userId, subjectId) {
        viewModel.resetAddState()
    }

    StudySessionScreen(
        addState = addState,
        onSave = { minutes, description ->
            viewModel.addSession(
                userId = userId,
                subjectId = subjectId,
                durationMinutes = minutes,
                description = description
            )
        }
    )
}