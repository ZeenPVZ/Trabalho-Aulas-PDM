package com.example.studytrack.di

import com.example.studytrack.data.datasource.StudySessionDataSource
import com.example.studytrack.data.datasource.StudySessionRemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
// Associa o contrato das sessões à implementação remota através do Hilt.
abstract class StudySessionDataSourceModule {

    // Associa a interface à implementação remota.
    @Binds
    // Indica ao Hilt qual a implementação de StudySessionDataSource.
    abstract fun bindStudySessionDataSource(
        implementation: StudySessionRemoteDataSource
    ): StudySessionDataSource
}