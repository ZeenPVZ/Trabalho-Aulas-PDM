package com.example.studytrack.presentations.subjects

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.studytrack.presentation.subjects.SubjectsScreen
import com.example.studytrack.viewmodel.SubjectsViewModel

@Composable
// Liga o ecrã das disciplinas ao estado e às ações do ViewModel.
fun SubjectsRoute(
    userId: String,
    viewModel: SubjectsViewModel,
    onSubjectClick: (String) -> Unit
) {
    val subjectsState by viewModel.subjectsState.collectAsState()
    val addState by viewModel.addState.collectAsState()

    LaunchedEffect(userId) {
        viewModel.loadSubjects(userId)
        viewModel.resetAddState()
    }

    SubjectsScreen(
        state = subjectsState,
        addState = addState,
        onSubjectClick = onSubjectClick,
        onAddSubject = { name ->
            viewModel.addSubject(userId, name)
        },
        onRetry = {
            viewModel.loadSubjects(userId)
        }
    )
}
