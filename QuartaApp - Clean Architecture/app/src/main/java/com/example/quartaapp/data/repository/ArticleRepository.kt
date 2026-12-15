package com.example.quartaapp.data.repository

import com.example.quartaapp.data.datasource.ArticleRemoteDataSource
import com.example.quartaapp.domain.model.Article
import com.example.quartaapp.domain.repository.ArticleRepository as ArticleRepositoryContract

class ArticleRepository(
    private val remoteDataSource: ArticleRemoteDataSource =
        ArticleRemoteDataSource()
) : ArticleRepositoryContract {

    override fun loadArticles(
        query: String?,
        onResult: (Result<List<Article>>) -> Unit
    ) {
        remoteDataSource.loadArticles(query, onResult)
    }
}