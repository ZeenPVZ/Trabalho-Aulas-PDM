package com.example.quartaapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.quartaapp.domain.repository.ArticleRepository as ArticleRepositoryContract
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ArticlesUiState(
    val loadState: ArticlesLoadState = ArticlesLoadState.Loading,
    val bookmarkedUrls: Set<String> = emptySet()
) {
    // Estas propriedades permitem à interface atual continuar a ler os dados.
    val articles
        get() = (loadState as? ArticlesLoadState.Success)?.articles.orEmpty()

    val isLoading
        get() = loadState is ArticlesLoadState.Loading

    val errorMessage
        get() = (loadState as? ArticlesLoadState.Error)?.message
}

@HiltViewModel
class ArticlesViewModel @Inject constructor(
    private val repository: ArticleRepositoryContract
) : ViewModel() {
    private var currentQuery: String? = "technology"

    private val _uiState = MutableStateFlow(ArticlesUiState())
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    fun loadArticles(query: String? = currentQuery) {
        currentQuery = query

        _uiState.update {
            it.copy(loadState = ArticlesLoadState.Loading)
        }

        repository.loadArticles(query) { result ->
            result.fold(
                onSuccess = { articles ->
                    _uiState.update {
                        it.copy(
                            loadState = ArticlesLoadState.Success(articles)
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            loadState = ArticlesLoadState.Error(
                                error.message ?: "Não foi possível carregar as notícias."
                            )
                        )
                    }
                }
            )
        }
    }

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
