package com.example.terceiraapp.ui.home.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.terceiraapp.repositories.ProductRepository
import com.example.terceiraapp.repositories.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Estado do ecrã de adição de produto (UI State).
 */
data class AddProductViewState(
    val name: String = "",
    val quantity: String = "1",
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel responsável por gerir a adição de um novo produto ao carrinho.
 */
@HiltViewModel
class AddProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddProductViewState())
    val uiState: StateFlow<AddProductViewState> = _uiState

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    fun updateQuantity(quantity: String) {
        _uiState.value = _uiState.value.copy(quantity = quantity)
    }

    /**
     * Valida e guarda o produto no Firestore através do repositório.
     */
    fun save(kartId: String, onSuccess: () -> Unit) {
        val quantity = _uiState.value.quantity.replace(",", ".").toDoubleOrNull()
        if (_uiState.value.name.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "preencha o nome")
            return
        }
        if (quantity == null) {
            _uiState.value = _uiState.value.copy(error = "quantidade inválida")
            return
        }

        productRepository.addProduct(kartId, _uiState.value.name.trim(), quantity).onEach { result ->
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
