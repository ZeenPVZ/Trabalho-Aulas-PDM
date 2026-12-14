package com.example.terceiraapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.terceiraapp.repositories.KartRepository
import com.example.terceiraapp.repositories.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Estado do ecrã de criação de carrinho (UI State).
 */
data class AddKartViewState(
    val name: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel responsável por gerir a criação de um novo carrinho de compras.
 */
@HiltViewModel
class AddKartViewModel @Inject constructor(
    private val kartRepository: KartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddKartViewState())
    val uiState: StateFlow<AddKartViewState> = _uiState

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    /**
     * Valida e guarda o novo carrinho no Firestore através do repositório.
     */
    fun save(onSuccess: () -> Unit) {
        if (_uiState.value.name.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "preencha o nome")
            return
        }
        kartRepository.add(_uiState.value.name.trim()).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                }
                is ResultWrapper.Success, is ResultWrapper.Sucess -> {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                    onSuccess()
                }
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
