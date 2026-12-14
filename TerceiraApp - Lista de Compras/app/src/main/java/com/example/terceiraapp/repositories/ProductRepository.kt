package com.example.terceiraapp.repositories

import com.example.terceiraapp.models.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Repositório responsável pela gestão dos produtos de cada carrinho no Firestore.
 */
class ProductRepository @Inject constructor(
    private val db: FirebaseFirestore
) {
    private fun products(kartId: String) =
        db.collection("karts").document(kartId).collection("products")

    /**
     * Obtém um Flow em tempo real com a lista de produtos de um carrinho específico.
     */
    fun fetchProducts(kartId: String): Flow<ResultWrapper<List<Product>>> = flow {
        try {
            emit(ResultWrapper.Loading())
            products(kartId)
                .snapshotFlow()
                .collect { result ->
                    val list = result.documents.mapNotNull { doc ->
                        doc.toObject(Product::class.java)?.also { it.id = doc.id }
                    }
                    emit(ResultWrapper.Success(list))
                }
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * Adiciona um novo produto a um carrinho.
     */
    fun addProduct(kartId: String, name: String, quantity: Double): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())
            products(kartId)
                .add(mapOf("name" to name, "quantity" to quantity, "checked" to false))
                .await()
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * Atualiza o estado de marcação (checked) de um produto.
     */
    fun updateChecked(kartId: String, productId: String, checked: Boolean): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())
            products(kartId).document(productId).update("checked", checked).await()
            emit(ResultWrapper.Success(Unit))
        } catch (e: Exception) {
            emit(ResultWrapper.Error(e.localizedMessage ?: ""))
        }
    }.flowOn(Dispatchers.IO)
}
