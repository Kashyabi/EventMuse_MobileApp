package com.example.eventmuseindividual.repo

import com.example.eventmuseindividual.model.UserModel
import com.google.firebase.auth.FirebaseUser

interface UserRepo {
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit)


    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit)

    fun addUserToDatabase(userId: String, model: UserModel, callback: (Boolean, String) -> Unit)


    fun getUserById(userId: String, callback: (Boolean, String, UserModel?) -> Unit)

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)

    fun logout(callback: (Boolean, String) -> Unit)

    fun getCurrentUser(): FirebaseUser?
}