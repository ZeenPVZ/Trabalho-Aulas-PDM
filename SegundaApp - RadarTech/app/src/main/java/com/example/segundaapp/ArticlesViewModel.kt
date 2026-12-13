package com.example.segundaapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ArticlesUiState(
    val articles : List<Article> = emptyList(),
    val isLoading: Boolean=false,
    val errorMessage: String? = null
)

class ArticlesViewModel : ViewModel(){
    private val repository = ArticleRepository()
    private var currentQuery: String? = "technology"

    private val _uiState = MutableStateFlow(ArticlesUiState())
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    fun loadArticles(query: String? = currentQuery){
        currentQuery=query

        _uiState.update {
            it.copy(isLoading = true, errorMessage = null)
        }

        repository.loadArticles(query) { result ->
            result.fold(
                onSuccess = { articles ->
                    _uiState.update {
                        it.copy(
                            articles = articles,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message
                                ?: "Nao e possivel carregar as noticias"
                        )
                    }
                }
            )
        }
    }

}