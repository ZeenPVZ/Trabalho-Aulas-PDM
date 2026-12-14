package com.example.terceiraapp.repositories

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Repositório responsável pela autenticação de utilizadores (Login e Registo)
 * e persistência dos dados do perfil no Firestore.
 */
class LoginRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val db: FirebaseFirestore
) {
    /**
     * Realiza o login com email e palavra-passe no Firebase Auth.
     */
    fun login(email: String, password: String): Flow<ResultWrapper<FirebaseUser>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val user = auth.signInWithEmailAndPassword(email, password).await().user
            if (user != null) {
                saveUser(user)
                emit(ResultWrapper.Success(user))
            } else {
                emit(ResultWrapper.Error("User is null"))
            }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Authentication failed"))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * Regista um novo utilizador com email e palavra-passe no Firebase Auth.
     */
    fun register(email: String, password: String): Flow<ResultWrapper<FirebaseUser>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val user = auth.createUserWithEmailAndPassword(email, password).await().user
            if (user != null) {
                saveUser(user)
                emit(ResultWrapper.Success(user))
            } else {
                emit(ResultWrapper.Error("User is null"))
            }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: "Registration failed"))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * Guarda ou atualiza os dados do utilizador na coleção "users" do Firestore,
     * usando o UID do Firebase Auth como ID do documento.
     */
    private suspend fun saveUser(user: FirebaseUser) {
        db.collection("users")
            .document(user.uid)
            .set(mapOf("email" to user.email), SetOptions.merge())
            .await()
    }
}
