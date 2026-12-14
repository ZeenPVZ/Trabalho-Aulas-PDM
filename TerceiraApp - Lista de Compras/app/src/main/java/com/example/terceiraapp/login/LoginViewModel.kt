package com.example.terceiraapp.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.terceiraapp.repositories.LoginRepository
import com.example.terceiraapp.repositories.ResultWrapper
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Estado do ecrã de login (UI State).
 */
data class LoginViewState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel responsável pela lógica de negócio e gestão de estado do ecrã de autenticação.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginRepository: LoginRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(LoginViewState())
    val uiState: StateFlow<LoginViewState> = _uiState

    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    /**
     * Executa a autenticação (login) com email e palavra-passe.
     */
    fun login(onSucess: () -> Unit) {
        if (!isValid()) return
        collect(
            loginRepository.login(_uiState.value.email.trim(), _uiState.value.password.trim()),
            onSucess
        )
    }

    /**
     * Executa o registo de um novo utilizador.
     */
    fun register(onSucess: () -> Unit) {
        if (!isValid()) return
        collect(
            loginRepository.register(_uiState.value.email.trim(), _uiState.value.password.trim()),
            onSucess
        )
    }

    private fun isValid(): Boolean {
        if (_uiState.value.email.isEmpty()) {
            _uiState.value = _uiState.value.copy(error = "Preencha o email")
            return false
        }
        if (_uiState.value.password.isEmpty()) {
            _uiState.value = _uiState.value.copy(error = "Preencha a palavra-passe")
            return false
        }
        return true
    }

    private fun collect(flow: Flow<ResultWrapper<FirebaseUser>>, onSucess: () -> Unit) {
        flow.onEach { result ->
            when (result) {
                is ResultWrapper.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                }
                is ResultWrapper.Success, is ResultWrapper.Sucess -> {
                    _uiState.value = _uiState.value.copy(isLoading = false, error = null)
                    onSucess()
                }
                is ResultWrapper.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message ?: "Autenticacao Falhada"
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
