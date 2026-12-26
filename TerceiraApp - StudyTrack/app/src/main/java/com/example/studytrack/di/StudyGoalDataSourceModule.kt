package com.example.studytrack.di

import com.example.studytrack.data.datasource.StudyGoalDataSource
import com.example.studytrack.data.datasource.StudyGoalRemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
// Associa o contrato dos objetivos à implementação remota através do Hilt.
abstract class StudyGoalDataSourceModule {

    @Binds
    // Indica ao Hilt qual a implementação de StudyGoalDataSource.
    abstract fun bindStudyGoalDataSource(
        implementation: StudyGoalRemoteDataSource
    ): StudyGoalDataSource
}