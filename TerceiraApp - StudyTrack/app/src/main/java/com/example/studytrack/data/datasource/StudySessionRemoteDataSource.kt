package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.StudySession
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

// Implementação que lê e guarda sessões no Firestore.
class StudySessionRemoteDataSource @Inject constructor(
    private val db: FirebaseFirestore
) : StudySessionDataSource {

    // Guarda uma sessão de estudo.
    // Cria uma sessão com a data atual e comunica o resultado da gravação.
    override fun addSession(
        userId: String,
        subjectId: String,
        durationMinutes: Int,
        description: String
    ): Flow<ResultWrapper<Unit>> = callbackFlow {

        trySend(ResultWrapper.Loading)

        val document = db.collection("users")
            .document(userId)
            .collection("sessions")
            .document()

        val session = StudySession(
            id = document.id,
            subjectId = subjectId,
            durationMinutes = durationMinutes,
            description = description.trim(),
            date = System.currentTimeMillis()
        )

        document.set(session)
            .addOnSuccessListener {
                trySend(ResultWrapper.Success(Unit))
                close()
            }
            .addOnFailureListener { error ->
                trySend(
                    ResultWrapper.Error(
                        error.message ?: "Erro ao guardar a sessão."
                    )
                )
                close()
            }

        awaitClose { }
    }

    // Observa as sessões de uma disciplina.
    // Filtra as sessões pela disciplina e ordena-as da mais recente para a mais antiga.
    override fun observeSessions(
        userId: String,
        subjectId: String
    ): Flow<ResultWrapper<List<StudySession>>> = callbackFlow {

        trySend(ResultWrapper.Loading)

        val listener = db.collection("users")
            .document(userId)
            .collection("sessions")
            .whereEqualTo("subjectId", subjectId)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    trySend(
                        ResultWrapper.Error(
                            error.message ?: "Erro ao carregar sessões."
                        )
                    )
                    close()
                    return@addSnapshotListener
                }

                val sessions = snapshot?.documents
                    ?.mapNotNull { document ->
                        document.toObject(StudySession::class.java)
                            ?.copy(id = document.id)
                    }
                    .orEmpty()
                    .sortedByDescending { it.date }

                trySend(ResultWrapper.Success(sessions))
            }

        // Remove o listener quando a observação termina.
        awaitClose {
            listener.remove()
        }
    }
}