package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.StudyGoal
import kotlinx.coroutines.flow.Flow

// Contrato para guardar e observar objetivos semanais.
interface StudyGoalDataSource {

    // Guarda a meta em minutos para a semana indicada.
    fun saveGoal(
        userId: String,
        subjectId: String,
        targetMinutes: Int,
        weekStartMillis: Long
    ): Flow<ResultWrapper<Unit>>

    // Observa o objetivo da disciplina nessa semana, se existir.
    fun observeGoal(
        userId: String,
        subjectId: String,
        weekStartMillis: Long
    ): Flow<ResultWrapper<StudyGoal?>>
}