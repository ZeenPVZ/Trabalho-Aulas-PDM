package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.StudySession
import kotlinx.coroutines.flow.Flow

// Define as operações disponíveis para as sessões de estudo.
// Contrato para guardar e consultar sessões de estudo.
interface StudySessionDataSource {

    // Guarda uma sessão com a duração e descrição indicadas.
    fun addSession(
        userId: String,
        subjectId: String,
        durationMinutes: Int,
        description: String
    ): Flow<ResultWrapper<Unit>>

    // Observa as sessões da disciplina selecionada.
    fun observeSessions(
        userId: String,
        subjectId: String
    ): Flow<ResultWrapper<List<StudySession>>>
}