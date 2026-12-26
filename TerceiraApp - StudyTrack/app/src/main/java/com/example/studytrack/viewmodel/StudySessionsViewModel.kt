package com.example.studytrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.repository.StudySessionRepository
import com.example.studytrack.model.StudySession
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
// Mantém os estados do histórico e do registo de sessões.
class StudySessionsViewModel @Inject constructor(
    private val repository: StudySessionRepository
) : ViewModel() {

    private val _sessionsState =
        MutableStateFlow<ResultWrapper<List<StudySession>>>(ResultWrapper.Loading)

    val sessionsState: StateFlow<ResultWrapper<List<StudySession>>> =
        _sessionsState.asStateFlow()

    private val _addState = MutableStateFlow<ResultWrapper<Unit>?>(null)

    val addState: StateFlow<ResultWrapper<Unit>?> =
        _addState.asStateFlow()

    private var observeJob: Job? = null

    // Substitui a observação anterior pelo histórico da disciplina escolhida.
    fun loadSessions(userId: String, subjectId: String) {
        observeJob?.cancel()

        observeJob = viewModelScope.launch {
            repository.observeSessions(userId, subjectId).collect { result ->
                _sessionsState.value = result
            }
        }
    }

    // Encaminha a gravação ao Repository e publica o resultado.
    fun addSession(
        userId: String,
        subjectId: String,
        durationMinutes: Int,
        description: String
    ) {
        viewModelScope.launch {
            repository.addSession(
                userId,
                subjectId,
                durationMinutes,
                description
            ).collect { result ->
                _addState.value = result
            }
        }
    }

    // Limpa o resultado da última gravação.
    fun resetAddState() {
        _addState.value = null
    }
}