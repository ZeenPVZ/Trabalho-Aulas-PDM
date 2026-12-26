package com.example.studytrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.repository.StudyGoalRepository
import com.example.studytrack.model.StudyGoal
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
// Coordena a leitura e a gravação dos objetivos semanais.
class StudyGoalsViewModel @Inject constructor(
    private val repository: StudyGoalRepository
) : ViewModel() {

    private val _goalState =
        MutableStateFlow<ResultWrapper<StudyGoal?>>(ResultWrapper.Loading)

    val goalState: StateFlow<ResultWrapper<StudyGoal?>> =
        _goalState.asStateFlow()

    private val _saveState = MutableStateFlow<ResultWrapper<Unit>?>(null)

    val saveState: StateFlow<ResultWrapper<Unit>?> =
        _saveState.asStateFlow()

    private var observeJob: Job? = null

    // Observa o objetivo da disciplina para a semana indicada.
    fun loadGoal(
        userId: String,
        subjectId: String,
        weekStartMillis: Long
    ) {
        observeJob?.cancel()

        observeJob = viewModelScope.launch {
            repository.observeGoal(
                userId,
                subjectId,
                weekStartMillis
            ).collect { result ->
                _goalState.value = result
            }
        }
    }

    // Encaminha a gravação do objetivo e atualiza o estado do formulário.
    fun saveGoal(
        userId: String,
        subjectId: String,
        targetMinutes: Int,
        weekStartMillis: Long
    ) {
        viewModelScope.launch {
            repository.saveGoal(
                userId,
                subjectId,
                targetMinutes,
                weekStartMillis
            ).collect { result ->
                _saveState.value = result
            }
        }
    }

    // Limpa o estado da última tentativa de guardar.
    fun resetSaveState() {
        _saveState.value = null
    }
}