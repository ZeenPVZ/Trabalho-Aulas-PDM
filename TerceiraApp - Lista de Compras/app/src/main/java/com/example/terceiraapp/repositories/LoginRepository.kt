package com.example.terceiraapp.repositories

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val auth: FirebaseAuth
) {
    fun login(email: String, password: String): Flow<ResultWrapper<FirebaseUser>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val user = auth.signInWithEmailAndPassword(email, password).await().user
            if (user != null) emit(ResultWrapper.Sucess(user))
            else emit(ResultWrapper.Error("Autenticacao Falhada"))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Autenticacao Falhada"))
        }
    }.flowOn(Dispatchers.IO)

    fun register(email: String, password: String): Flow<ResultWrapper<FirebaseUser>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val user = auth.createUserWithEmailAndPassword(email, password).await().user
            if (user != null) emit(ResultWrapper.Sucess(user))
            else emit(ResultWrapper.Error("Usuario Invalido"))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Usuario Invalido"))
        }
    }.flowOn(Dispatchers.IO)
}
