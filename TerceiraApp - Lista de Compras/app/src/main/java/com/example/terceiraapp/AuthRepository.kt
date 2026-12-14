package com.example.terceiraapp

import com.google.firebase.auth.FirebaseAuth

class AuthRepository{
    private val auth = FirebaseAuth.getInstance()

    val  currentUid: String?
        get() = auth.currentUser?.uid

    fun register(email: String, password: String, onResult: (uid: String?, error: String?)-> Unit){
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { onResult(it.user?.uid, null) }
            .addOnFailureListener { onResult(null, it.message) }
    }
    fun login(email: String, password: String, onResult: (uid: String?, error: String?) -> Unit){
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { onResult(it.user?.uid, null) }
            .addOnFailureListener { onResult(null, it.message) }
    }
    fun logout(){
        auth.signOut()
    }
}