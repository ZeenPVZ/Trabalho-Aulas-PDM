package com.example.terceiraapp

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo Hilt para fornecimento de instâncias globais (Singletons)
 * de serviços do Firebase (Firestore e FirebaseAuth) na aplicação.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Fornece a instância singleton do FirebaseFirestore.
     */
    @Provides
    @Singleton
    fun firestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    /**
     * Fornece a instância singleton do FirebaseAuth.
     */
    @Provides
    @Singleton
    fun auth(): FirebaseAuth = FirebaseAuth.getInstance()
}
