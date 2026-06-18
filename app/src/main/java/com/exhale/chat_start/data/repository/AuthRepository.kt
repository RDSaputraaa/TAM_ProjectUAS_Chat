package com.exhale.chat_start.data.repository

class AuthRepository {
    fun login(email: String, pass: String): Boolean {
        return email.isNotEmpty() && pass.length >= 6
    }

    fun register(email: String, pass: String): Boolean {
        return email.contains("@") && pass.length >= 6
    }

    fun logout() {}

    fun getCurrentUserEmail(): String? = "User"
    
    fun isUserLoggedIn(): Boolean = false
}