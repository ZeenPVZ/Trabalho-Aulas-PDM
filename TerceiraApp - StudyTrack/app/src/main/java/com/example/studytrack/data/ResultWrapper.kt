package com.example.studytrack.data

// Representa os estados possíveis de uma operação assíncrona.
sealed interface ResultWrapper<out T> {

    // Indica que a operação ainda está em curso.
    data object Loading : ResultWrapper<Nothing>

    // Transporta o resultado de uma operação concluída.
    data class Success<T>(
        val data: T
    ) : ResultWrapper<T>

    // Transporta uma mensagem quando ocorre uma falha.
    data class Error(
        val message: String
    ) : ResultWrapper<Nothing>
}