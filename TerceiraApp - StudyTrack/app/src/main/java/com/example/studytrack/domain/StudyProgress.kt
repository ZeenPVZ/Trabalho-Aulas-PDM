package com.example.studytrack.domain

import com.example.studytrack.model.StudyGoal
import com.example.studytrack.model.StudySession

// Agrupa os minutos estudados, a meta e a fração de progresso.
data class StudyProgress(
    val minutesStudied: Int,
    val targetMinutes: Int,
    val fraction: Float
)

// Soma os minutos da disciplina dentro da semana e limita a fração ao intervalo de 0 a 1.
fun calculateWeeklyProgress(
    goal: StudyGoal,
    sessions: List<StudySession>,
    weekEndMillis: Long
): StudyProgress {
    require(weekEndMillis > goal.weekStartMillis)

    val minutesStudied = sessions
        .filter {
            it.subjectId == goal.subjectId &&
                    it.date >= goal.weekStartMillis &&
                    it.date < weekEndMillis
        }
        .sumOf { it.durationMinutes.coerceAtLeast(0) }

    val fraction = if (goal.targetMinutes > 0) {
        (minutesStudied.toFloat() / goal.targetMinutes)
            .coerceIn(0f, 1f)
    } else {
        0f
    }

    return StudyProgress(
        minutesStudied = minutesStudied,
        targetMinutes = goal.targetMinutes,
        fraction = fraction
    )
}