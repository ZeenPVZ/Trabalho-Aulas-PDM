package com.example.studytrack.model

/**
 * Representa uma sessão de estudo.
 */
// Representa uma sessão com disciplina, duração, descrição e data em milissegundos.
data class StudySession(
    val id: String = "",
    val subjectId: String = "",
    val durationMinutes: Int = 0,
    val description: String = "",
    val date: Long = 0L
)