package com.example.studytrack.data.repository

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.data.datasource.SubjectDataSource
import com.example.studytrack.model.Subject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

// Intermedeia o acesso aos dados das disciplinas e valida os nomes.
class SubjectRepository @Inject constructor(
    private val dataSource: SubjectDataSource
) {

    // Disponibiliza ao ViewModel as alterações recebidas da fonte de dados.
    fun observeSubjects(
        userId: String
    ): Flow<ResultWrapper<List<Subject>>> {
        return dataSource.observeSubjects(userId)
    }

    // Remove espaços nas extremidades e rejeita nomes vazios antes de guardar.
    fun addSubject(
        userId: String,
        name: String
    ): Flow<ResultWrapper<Unit>> {

        // Remove espaços no início e no fim.
        val cleanName = name.trim()

        if (cleanName.isBlank()) {
            return flowOf(
                ResultWrapper.Error("Introduz o nome da disciplina.")
            )
        }

        return dataSource.addSubject(userId, cleanName)
    }
}