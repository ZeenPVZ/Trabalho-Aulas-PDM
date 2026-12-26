package com.example.studytrack.data.repository

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.datasource.StudyGoalDataSource
import com.example.studytrack.model.StudyGoal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

// Intermedeia as operações relativas aos objetivos semanais.
class StudyGoalRepository @Inject constructor(
    private val dataSource: StudyGoalDataSource
) {

    // Valida os dados antes de guardar o objetivo.
    // Valida os identificadores, a semana e a meta antes de guardar.
    fun saveGoal(
        userId: String,
        subjectId: String,
        targetMinutes: Int,
        weekStartMillis: Long
    ): Flow<ResultWrapper<Unit>> {

        if (
            userId.isBlank() ||
            subjectId.isBlank() ||
            targetMinutes <= 0 ||
            weekStartMillis <= 0
        ) {
            return flowOf(
                ResultWrapper.Error(
                    "Os dados do objetivo são inválidos."
                )
            )
        }

        return dataSource.saveGoal(
            userId = userId,
            subjectId = subjectId,
            targetMinutes = targetMinutes,
            weekStartMillis = weekStartMillis
        )
    }

    // Observa o objetivo da semana.
    // Disponibiliza o objetivo da semana à camada superior.
    fun observeGoal(
        userId: String,
        subjectId: String,
        weekStartMillis: Long
    ): Flow<ResultWrapper<StudyGoal?>> {

        return dataSource.observeGoal(
            userId = userId,
            subjectId = subjectId,
            weekStartMillis = weekStartMillis
        )
    }
}