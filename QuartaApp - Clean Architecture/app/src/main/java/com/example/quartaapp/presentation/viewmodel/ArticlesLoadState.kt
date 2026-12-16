package com.example.quartaapp.presentation.viewmodel

import com.example.quartaapp.domain.model.Article

sealed interface ArticlesLoadState {
    data object Loading : ArticlesLoadState

    data class Success(
        val articles: List<Article>
    ) : ArticlesLoadState

    data class Error(
        val message: String
    ) : ArticlesLoadState
}