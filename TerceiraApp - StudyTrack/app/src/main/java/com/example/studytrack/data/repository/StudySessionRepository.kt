package com.example.studytrack.data.repository

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.datasource.StudySessionDataSource
import com.example.studytrack.model.StudySession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

// Intermedeia as operações de dados das sessões.
class StudySessionRepository @Inject constructor(
    private val dataSource: StudySessionDataSource
) {

    // Valida os dados antes de guardar uma sessão.
    // Valida a duração e a disciplina antes de enviar a sessão à fonte de dados.
    fun addSession(
        userId: String,
        subjectId: String,
        durationMinutes: Int,
        description: String
    ): Flow<ResultWrapper<Unit>> {

        if (durationMinutes <= 0 || subjectId.isBlank()) {
            return flowOf(
                ResultWrapper.Error(
                    "Seleciona uma disciplina e uma duração válida."
                )
            )
        }

        return dataSource.addSession(
            userId = userId,
            subjectId = subjectId,
            durationMinutes = durationMinutes,
            description = description
        )
    }

    // Observa as sessões da disciplina selecionada.
    // Disponibiliza o histórico da disciplina ao ViewModel.
    fun observeSessions(
        userId: String,
        subjectId: String
    ): Flow<ResultWrapper<List<StudySession>>> {

        return dataSource.observeSessions(
            userId = userId,
            subjectId = subjectId
        )
    }
}