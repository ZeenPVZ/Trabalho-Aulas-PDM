package com.example.studytrack.di

import com.example.studytrack.data.datasource.SubjectDataSource
import com.example.studytrack.data.datasource.SubjectRemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
// Associa o contrato das disciplinas à implementação remota através do Hilt.
abstract class SubjectDataSourceModule {

    // Define a implementação usada para esta interface.
    @Binds
    // O Hilt usa esta associação quando uma classe pede SubjectDataSource.
    abstract fun bindSubjectDataSource(
        implementation: SubjectRemoteDataSource
    ): SubjectDataSource
}