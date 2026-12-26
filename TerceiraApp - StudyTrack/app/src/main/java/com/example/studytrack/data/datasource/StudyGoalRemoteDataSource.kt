package com.example.studytrack.data.datasource

import com.example.studytrack.data.ResultWrapper
import com.example.studytrack.model.StudyGoal
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

// Implementação que guarda e observa objetivos no Firestore.
class StudyGoalRemoteDataSource @Inject constructor(
    private val db: FirebaseFirestore
) : StudyGoalDataSource {

    // Guarda o objetivo semanal de uma disciplina.
    // Usa a disciplina e o início da semana para identificar o objetivo a guardar.
    override fun saveGoal(
        userId: String,
        subjectId: String,
        targetMinutes: Int,
        weekStartMillis: Long
    ): Flow<ResultWrapper<Unit>> = callbackFlow {

        trySend(ResultWrapper.Loading)

        // Cada disciplina tem um objetivo por semana.
        val goalId = "${subjectId}_$weekStartMillis"

        val document = db.collection("users")
            .document(userId)
            .collection("goals")
            .document(goalId)

        val goal = StudyGoal(
            id = goalId,
            subjectId = subjectId,
            targetMinutes = targetMinutes,
            weekStartMillis = weekStartMillis
        )

        document.set(goal)
            .addOnSuccessListener {
                trySend(ResultWrapper.Success(Unit))
                close()
            }
            .addOnFailureListener { error ->
                trySend(
                    ResultWrapper.Error(
                        error.message ?: "Erro ao guardar o objetivo."
                    )
                )
                close()
            }

        awaitClose { }
    }

    // Observa o objetivo semanal da disciplina.
    // Observa o documento do objetivo. Um resultado nulo indica que ainda não existe meta.
    override fun observeGoal(
        userId: String,
        subjectId: String,
        weekStartMillis: Long
    ): Flow<ResultWrapper<StudyGoal?>> = callbackFlow {

        trySend(ResultWrapper.Loading)

        val goalId = "${subjectId}_$weekStartMillis"

        val listener = db.collection("users")
            .document(userId)
            .collection("goals")
            .document(goalId)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    trySend(
                        ResultWrapper.Error(
                            error.message ?: "Erro ao carregar o objetivo."
                        )
                    )
                    close()
                    return@addSnapshotListener
                }

                val goal = snapshot?.toObject(StudyGoal::class.java)

                trySend(ResultWrapper.Success(goal))
            }

        // Remove o listener quando a observação termina.
        awaitClose {
            listener.remove()
        }
    }
}