package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.Subject
import kotlinx.coroutines.flow.Flow

// Define as operações disponíveis para as disciplinas.
// Contrato das operações de dados das disciplinas.
interface SubjectDataSource {

    // Expõe alterações à lista de disciplinas através de um Flow.
    fun observeSubjects(
        userId: String
    ): Flow<ResultWrapper<List<Subject>>>

    // Expõe a operação de adicionar uma disciplina.
    fun addSubject(
        userId: String,
        name: String
    ): Flow<ResultWrapper<Unit>>
}