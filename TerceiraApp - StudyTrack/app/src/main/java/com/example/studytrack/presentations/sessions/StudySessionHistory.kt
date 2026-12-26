package com.example.studytrack.presentation.sessions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.StudySession
import com.example.studytrack.presentation.components.ResultContent
import com.example.studytrack.viewmodel.StudySessionsViewModel
import java.text.DateFormat
import java.util.Date

@Composable
// Apresenta o estado do histórico e permite repetir o carregamento.
fun StudySessionHistory(
    state: ResultWrapper<List<StudySession>>,
    onRetry: () -> Unit
) {
    ResultContent(
        state = state,
        onRetry = onRetry
    ) { sessions ->
        if (sessions.isEmpty()) {
            Text("Ainda não existem sessões de estudo.")
        } else {
            StudySessionList(sessions = sessions)
        }
    }
}

@Composable
// Organiza as sessões numa lista de cartões.
private fun StudySessionList(
    sessions: List<StudySession>
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(sessions, key = { it.id }) { session ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("${session.durationMinutes} minutos")
                    Text(session.description)
                    Text(
                        DateFormat.getDateInstance(DateFormat.MEDIUM)
                            .format(Date(session.date))
                    )
                }
            }
        }
    }
}

@Composable
// Observa o estado do histórico no ViewModel e inicia o carregamento.
fun StudySessionHistoryRoute(
    userId: String,
    subjectId: String,
    viewModel: StudySessionsViewModel
) {
    val state by viewModel.sessionsState.collectAsState()

    LaunchedEffect(userId, subjectId) {
        viewModel.loadSessions(userId, subjectId)
    }

    StudySessionHistory(
        state = state,
        onRetry = { viewModel.loadSessions(userId, subjectId) }
    )
}
