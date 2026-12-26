package com.example.studytrack.domain

// Verifica se a duração introduzida é um número inteiro positivo.
// Converte o texto em minutos inteiros positivos. Devolve null quando o valor é inválido.
fun validateDuration(duration: String): Int? {
    val minutes = duration.trim().toIntOrNull()

    return if (minutes != null && minutes > 0) {
        minutes
    } else {
        null
    }
}