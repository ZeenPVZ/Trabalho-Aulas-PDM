package com.example.quartaapp

import androidx.lifecycle.ViewModel
import com.example.quartaapp.data.repository.ArticleRepository
import com.example.quartaapp.domain.model.Article
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado da interface de utilizador (UI State) para a lista de artigos.
 */
data class ArticlesUiState(
    val articles: List<Article> = emptyList(),   // Lista de artigos carregados
    val isLoading: Boolean = false,              // Indicador de carregamento
    val errorMessage: String? = null,            // Mensagem de erro caso ocorra falha
    val bookmarkedUrls: Set<String> = emptySet() // URLs dos artigos guardados/favoritos
)

/**
 * ViewModel que gere o estado dos artigos, comunicação com o repositório
 * e lógica de favoritos (bookmarks).
 */
class ArticlesViewModel : ViewModel() {
    private val repository = ArticleRepository()
    private var currentQuery: String? = "technology"

    private val _uiState = MutableStateFlow(ArticlesUiState())
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    /**
     * Carrega os artigos através do repositório com base numa query opcional.
     */
    fun loadArticles(query: String? = currentQuery) {
        currentQuery = query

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

    /**
     * Alterna o estado de favorito (bookmark) de um artigo pelo seu URL.
     */
    fun toggleBookmark(url: String) {
        _uiState.update { state ->
            val updatedUrls = if (url in state.bookmarkedUrls) {
                state.bookmarkedUrls - url
            } else {
                state.bookmarkedUrls + url
            }

            state.copy(bookmarkedUrls = updatedUrls)
        }
    }
}
