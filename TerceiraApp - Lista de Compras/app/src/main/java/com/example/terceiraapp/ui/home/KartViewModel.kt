package com.example.terceiraapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.terceiraapp.models.Kart
import com.example.terceiraapp.repositories.KartRepository
import com.example.terceiraapp.repositories.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

data class KartViewState(
    val karts: List<Kart> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class KartViewModel @Inject constructor(
    private val kartRepository: KartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KartViewState())
    val uiState: StateFlow<KartViewState> = _uiState

    fun load() {
        kartRepository.fetch().onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                }
                is ResultWrapper.Success, is ResultWrapper.Sucess -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        karts = result.data ?: emptyList()
                    )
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
