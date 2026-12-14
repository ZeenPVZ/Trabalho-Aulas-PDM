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

data class KartDetailViewState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class KartDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KartDetailViewState())
    val uiState: StateFlow<KartDetailViewState> = _uiState

    fun load(kartId: String) {
        productRepository.fetchProducts(kartId).onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                }
                is ResultWrapper.Success, is ResultWrapper.Sucess -> {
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
            }
        }.launchIn(viewModelScope)
    }

    fun toggle(kartId: String, product: Product) {
        val productId = product.id ?: return
        val newValue = !(product.checked ?: false)

        productRepository.updateChecked(kartId, productId, newValue).onEach { result ->
            if (result is ResultWrapper.Success || result is ResultWrapper.Sucess) {
                load(kartId)
            } else if (result is ResultWrapper.Error) {
                _uiState.value = _uiState.value.copy(error = result.message)
            }
        }.launchIn(viewModelScope)
    }
}
