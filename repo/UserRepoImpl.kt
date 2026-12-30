package com.example.eventmuseindividual.repo

import com.example.eventmuseindividual.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore

class UserRepoImpl : UserRepo {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    override fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                callback(true, "Login successful")
            }
            .addOnFailureListener { e ->
                callback(false, e.localizedMessage ?: "Login failed")
            }
    }

    override fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val userId = result.user?.uid ?: ""
                callback(true, "Registration successful", userId)
            }
            .addOnFailureListener { e ->
                callback(false, e.localizedMessage ?: "Registration failed", "")
            }
    }

    override fun addUserToDatabase(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        firestore.collection("users").document(userId)
            .set(model)
            .addOnSuccessListener {
                callback(true, "User added to database successfully")
            }
            .addOnFailureListener { e ->
                callback(false, e.localizedMessage ?: "Failed to add user to database")
            }
    }

    override fun getUserById(userId: String, callback: (Boolean, String, UserModel?) -> Unit) {
        firestore.collection("users").document(userId)
            .get()
            .addOnSuccessListener { document ->
                val user = document.toObject(UserModel::class.java)
                if (user != null) {
                    callback(true, "User fetched successfully", user)
                } else {
                    callback(false, "User not found", null)
                }
            }
            .addOnFailureListener { e ->
                callback(false, e.localizedMessage ?: "Failed to fetch user", null)
            }
    }

    override fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                callback(true, "Password reset email sent")
            }
            .addOnFailureListener { e ->
                callback(false, e.localizedMessage ?: "Failed to send reset email")
            }
    }

    override fun logout(callback: (Boolean, String) -> Unit) {
        try {
            auth.signOut()
            callback(true, "Logged out successfully")
        } catch (e: Exception) {
            callback(false, e.localizedMessage ?: "Logout failed")
        }
    }

    override fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }
}
