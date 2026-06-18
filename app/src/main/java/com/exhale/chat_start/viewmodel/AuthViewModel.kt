package com.exhale.chat_start.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.exhale.chat_start.data.repository.AuthRepository

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _username = MutableStateFlow(repository.getCurrentUserEmail() ?: "")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun login(email: String, pass: String, onSuccess: () -> Unit) {
        if (repository.login(email, pass)) {
            _username.value = email
            _authError.value = null
            onSuccess()
        } else {
            _authError.value = "Login failed (Email & Pass min 6 char)"
        }
    }

    fun register(email: String, pass: String, onSuccess: () -> Unit) {
        if (repository.register(email, pass)) {
            _username.value = email
            _authError.value = null
            onSuccess()
        } else {
            _authError.value = "Registration failed (Invalid email or pass < 6)"
        }
    }

    fun clearError() {
        _authError.value = null
    }

    fun logout() {
        repository.logout()
        _username.value = ""
    }
}