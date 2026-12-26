package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.Subject
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

// Implementação que lê e guarda disciplinas no Firestore.
class SubjectRemoteDataSource @Inject constructor(
    private val db: FirebaseFirestore
) : SubjectDataSource {

    // Observa as disciplinas e comunica alterações à aplicação.
    // Converte as atualizações do Firestore em estados do Flow. O listener é removido quando a observação termina.
    override fun observeSubjects(
        userId: String
    ): Flow<ResultWrapper<List<Subject>>> = callbackFlow {
        trySend(ResultWrapper.Loading)

        val listener = db.collection("users")
            .document(userId)
            .collection("subjects")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    trySend(
                        ResultWrapper.Error(
                            error.message ?: "Erro ao carregar disciplinas."
                        )
                    )
                    close()
                    return@addSnapshotListener
                }

                val subjects = snapshot?.documents?.mapNotNull { document ->
                    document.toObject(Subject::class.java)
                        ?.copy(id = document.id)
                }.orEmpty()

                trySend(ResultWrapper.Success(subjects))
            }

        // Remove o listener quando a observação termina.
        awaitClose {
            listener.remove()
        }
    }

    // Guarda uma disciplina no Firestore.
    // Cria um documento para a disciplina e comunica o resultado da gravação.
    override fun addSubject(
        userId: String,
        name: String
    ): Flow<ResultWrapper<Unit>> = callbackFlow {

        trySend(ResultWrapper.Loading)

        val document = db.collection("users")
            .document(userId)
            .collection("subjects")
            .document()

        val subject = Subject(
            id = document.id,
            name = name
        )

        document.set(subject)
            .addOnSuccessListener {
                trySend(ResultWrapper.Success(Unit))
                close()
            }
            .addOnFailureListener { error ->
                trySend(
                    ResultWrapper.Error(
                        error.message ?: "Erro ao guardar a disciplina."
                    )
                )
                close()
            }

        awaitClose { }
    }
}