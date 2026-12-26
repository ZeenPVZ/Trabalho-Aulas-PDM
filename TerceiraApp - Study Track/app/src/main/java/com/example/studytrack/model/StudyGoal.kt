package com.example.studytrack.model

/**
 * Representa um objetivo semanal de estudo.
 */
data class StudyGoal(
    val id: String = "",
    val subjectId: String = "",
    val targetMinutes: Int = 0,
    val weekStartMillis: Long = 0L
)