package com.example.studytrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.repository.SubjectRepository
import com.example.studytrack.model.Subject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
// Mantém o estado das disciplinas e coordena as operações do Repository.
class SubjectsViewModel @Inject constructor(
    private val repository: SubjectRepository
) : ViewModel() {

    private val _subjectsState =
        MutableStateFlow<ResultWrapper<List<Subject>>>(ResultWrapper.Loading)

    val subjectsState: StateFlow<ResultWrapper<List<Subject>>> =
        _subjectsState.asStateFlow()

    private val _addState = MutableStateFlow<ResultWrapper<Unit>?>(null)

    val addState: StateFlow<ResultWrapper<Unit>?> =
        _addState.asStateFlow()

    private var observeJob: Job? = null

    // Cancela a observação anterior e passa a emitir as disciplinas do utilizador indicado.
    fun loadSubjects(userId: String) {
        observeJob?.cancel()

        observeJob = viewModelScope.launch {
            repository.observeSubjects(userId).collect { result ->
                _subjectsState.value = result
            }
        }
    }

    // Executa a operação de adicionar e publica o resultado no estado do formulário.
    fun addSubject(userId: String, name: String) {
        viewModelScope.launch {
            repository.addSubject(userId, name).collect { result ->
                _addState.value = result
            }
        }
    }

    // Limpa o estado da última tentativa de adicionar.
    fun resetAddState() {
        _addState.value = null
    }
}