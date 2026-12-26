package com.example.studytrack.model

/**
 * Representa um objetivo semanal de estudo.
 */
// Representa a meta de minutos de uma disciplina numa semana.
data class StudyGoal(
    val id: String = "",
    val subjectId: String = "",
    val targetMinutes: Int = 0,
    val weekStartMillis: Long = 0L
)