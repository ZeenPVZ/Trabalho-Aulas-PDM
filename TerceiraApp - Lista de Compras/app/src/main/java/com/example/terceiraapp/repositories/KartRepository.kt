package com.example.terceiraapp.repositories

import com.example.terceiraapp.models.Kart
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Repositório responsável pela gestão dos carrinhos de compras (Karts) no Firestore.
 */
class KartRepository @Inject constructor(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    /**
     * Obtém um Flow em tempo real com a lista de carrinhos associados ao utilizador atual.
     */
    fun fetch(): Flow<ResultWrapper<List<Kart>>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val uid = auth.currentUser?.uid ?: throw Exception("Sem sessão iniciada")

            db.collection("karts")
                .whereArrayContains("userIds", uid)
                .snapshotFlow()
                .collect { result ->
                    val karts = result.documents.mapNotNull { doc ->
                        doc.toObject(Kart::class.java)?.also { it.id = doc.id }
                    }
                    emit(ResultWrapper.Success(karts))
                }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * Adiciona um novo carrinho de compras associado ao utilizador atual.
     */
    fun add(name: String): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())
            val uid = auth.currentUser?.uid ?: throw Exception("Sem sessão iniciada")

            db.collection("karts")
                .add(mapOf("name" to name, "userIds" to listOf(uid)))
                .await()
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)
}
