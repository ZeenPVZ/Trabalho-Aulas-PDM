package com.example.terceiraapp.repositories

/**
 * Classe selada (sealed class) para encapsular estados de operações assíncronas
 * (Carregamento, Sucesso ou Erro) juntamente com os dados ou mensagens associadas.
 */
sealed class ResultWrapper<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data: T) : ResultWrapper<T>(data)
    class Sucess<T>(data: T) : ResultWrapper<T>(data) // Alias para compatibilidade
    class Error<T>(message: String, data: T? = null) : ResultWrapper<T>(data, message)
    class Loading<T>(data: T? = null) : ResultWrapper<T>(data)
}
