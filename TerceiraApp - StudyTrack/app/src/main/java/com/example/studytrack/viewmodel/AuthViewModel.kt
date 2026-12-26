package com.example.studytrack.viewmodel

import androidx.lifecycle.ViewModel
import com.example.studytrack.data.ResultWrapper
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.AuthResult
import com.google.android.gms.tasks.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _userId = MutableStateFlow(auth.currentUser?.uid)
    val userId: StateFlow<String?> = _userId.asStateFlow()

    private val _operationState = MutableStateFlow<ResultWrapper<String>?>(null)
    val operationState: StateFlow<ResultWrapper<String>?> = _operationState.asStateFlow()

    private val authStateListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
        _userId.value = firebaseAuth.currentUser?.uid
    }

    init {
        auth.addAuthStateListener(authStateListener)
    }

    fun signIn(email: String, password: String) {
        authenticate {
            auth.signInWithEmailAndPassword(email.trim(), password)
        }
    }

    fun createAccount(email: String, password: String) {
        authenticate {
            auth.createUserWithEmailAndPassword(email.trim(), password)
        }
    }

    private fun authenticate(operation: () -> Task<AuthResult>) {
        _operationState.value = ResultWrapper.Loading

        operation()
            .addOnSuccessListener { result ->
                val uid = result.user?.uid
                _operationState.value = if (uid == null) {
                    ResultWrapper.Error("Não foi possível obter a conta.")
                } else {
                    ResultWrapper.Success<String>(uid)
                }
            }
            .addOnFailureListener { error ->
                _operationState.value = ResultWrapper.Error(error.toAccountMessage())
            }
    }

    fun signOut() {
        auth.signOut()
        _operationState.value = null
    }

    fun clearOperationState() {
        _operationState.value = null
    }

    override fun onCleared() {
        auth.removeAuthStateListener(authStateListener)
    }

    private fun Exception.toAccountMessage(): String = when (this) {
        is FirebaseAuthWeakPasswordException ->
            "A palavra-passe deve ter pelo menos 6 caracteres."
        is FirebaseAuthUserCollisionException ->
            "Já existe uma conta associada a este email."
        is FirebaseAuthInvalidUserException,
        is FirebaseAuthInvalidCredentialsException ->
            "Email ou palavra-passe inválidos."
        else -> message ?: "Não foi possível concluir a operação. Tenta novamente."
    }
}
