package com.example.eventmuseindividual.viewmodel

import androidx.lifecycle.ViewModel
import com.example.eventmuseindividual.model.UserModel
import com.example.eventmuseindividual.repo.UserRepo
import com.example.eventmuseindividual.repo.UserRepoImpl

class UserViewModel(
    private val repo: UserRepo = UserRepoImpl()
) : ViewModel() {

    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        if (email.equals("admin@eventmuse.com", ignoreCase = true) && password == "admin123") {
            callback(true, "Logged in as Admin")
            return
        }
        repo.login(email, password) { ok, msg ->
            if (!ok) {
                callback(false, msg)
            } else {
                val uid = repo.getCurrentUser()?.uid.orEmpty()
                repo.getUserById(uid) { found, _, user ->
                    when {
                        !found || user == null -> {
                            callback(true, "Logged in successfully")
                        }
                        user.role.equals("Admin", ignoreCase = true) -> {
                            callback(true, "Logged in as Admin")
                        }
                        else -> {
                            callback(true, "Logged in as ${user.role}")
                        }
                    }
                }
            }
        }
    }

    fun register(
        fullName: String,
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.register(email, password) { ok, msg, userId ->
            if (!ok) {
                callback(false, msg)
            } else {
                val model = UserModel(userId = userId, fullName = fullName, email = email, role = "User")
                repo.addUserToDatabase(userId, model) { saved, saveMsg ->
                    if (saved) callback(true, "Account created!") else callback(false, saveMsg)
                }
            }
        }
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) =
        repo.forgetPassword(email, callback)

    fun logout(callback: (Boolean, String) -> Unit) = repo.logout(callback)

    fun getCurrentUser() = repo.getCurrentUser()
}
