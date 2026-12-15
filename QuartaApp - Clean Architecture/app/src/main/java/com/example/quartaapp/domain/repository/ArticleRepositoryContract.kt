package com.example.quartaapp.domain.repository

import com.example.quartaapp.domain.model.Article

/**
 * Contrato de repositório de artigos (Camada Domain).
 */
interface ArticleRepository {
    fun loadArticles(
        query: String?,
        onResult: (Result<List<Article>>) -> Unit
    )
}
