package com.example.terceiraapp.ui.home.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.terceiraapp.models.Product
import com.example.terceiraapp.repositories.ProductRepository
import com.example.terceiraapp.repositories.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import kotlinx.coroutines.Job

/**
 * Estado do ecrã de detalhes do carrinho (UI State).
 */
data class KartDetailViewState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel responsável por gerir a lista de produtos de um carrinho e a alternância de estado de compra.
 */
@HiltViewModel
class KartDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KartDetailViewState())
    val uiState: StateFlow<KartDetailViewState> = _uiState

    private var loadJob: Job? = null

    /**
     * Carrega os produtos de um carrinho específico em tempo real.
     */
    fun load(kartId: String) {
        loadJob?.cancel()
        loadJob = productRepository.fetchProducts(kartId).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                }
                is ResultWrapper.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        products = result.data ?: emptyList()
                    )
                }
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                else -> {
                    if (result.data != null) {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            products = result.data
                        )
                    }
                }
            }
        }.launchIn(viewModelScope)
    }

    /**
     * Alterna o estado de marcação (checked) de um produto.
     */
    fun toggle(kartId: String, product: Product) {
        val productId = product.id ?: return
        val newValue = !(product.checked ?: false)

        productRepository.updateChecked(kartId, productId, newValue).onEach { result ->
            if (result is ResultWrapper.Error) {
                _uiState.value = _uiState.value.copy(error = result.message)
            }
        }.launchIn(viewModelScope)
    }
}
