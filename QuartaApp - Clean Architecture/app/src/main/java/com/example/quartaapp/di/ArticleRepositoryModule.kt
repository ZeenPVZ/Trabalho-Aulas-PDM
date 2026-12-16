package com.example.quartaapp.di

import com.example.quartaapp.data.repository.ArticleRepository
import com.example.quartaapp.domain.repository.ArticleRepository as ArticleRepositoryContract
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ArticleRepositoryModule {

    @Binds
    abstract fun bindArticleRepository(
        implementation: ArticleRepository
    ): ArticleRepositoryContract
}