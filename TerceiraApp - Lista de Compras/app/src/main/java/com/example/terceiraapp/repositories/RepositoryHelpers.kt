package com.example.terceiraapp.repositories

import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

/**
 * Extensão para converter consultas do Firestore (Query) num Flow reativo
 * utilizando snapshot listeners em tempo real.
 */
fun Query.snapshotFlow(): Flow<QuerySnapshot> = callbackFlow {
    val listenerRegistration = addSnapshotListener { value, error ->
        if (error != null) {
            close(error)
            return@addSnapshotListener
        }
        if (value != null) trySend(value)
    }
    awaitClose { listenerRegistration.remove() }
}
