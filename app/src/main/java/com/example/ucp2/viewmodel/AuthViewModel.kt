package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.repository.TernakRepository
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val message: String? = null,
    val errorMessage: String? = null
)

class AuthViewModel(private val repository: TernakRepository) : ViewModel() {

    var uiState by mutableStateOf(AuthUiState())
        private set

    fun isLoggedIn(): Boolean = repository.isLoggedIn()

    fun getUsername(): String = repository.getUsername()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(errorMessage = "Email dan password wajib diisi")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            val result = repository.login(email.trim(), password)
            uiState = result.fold(
                onSuccess = { response ->
                    AuthUiState(
                        isLoading = false,
                        isSuccess = true,
                        message = response.message
                    )
                },
                onFailure = { error ->
                    AuthUiState(
                        isLoading = false,
                        isSuccess = false,
                        errorMessage = error.message ?: "Login gagal"
                    )
                }
            )
        }
    }

    fun register(username: String, email: String, password: String) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(errorMessage = "Semua kolom wajib diisi")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)
            val result = repository.register(username.trim(), email.trim(), password)
            uiState = result.fold(
                onSuccess = { msg ->
                    AuthUiState(
                        isLoading = false,
                        isSuccess = true,
                        message = msg
                    )
                },
                onFailure = { error ->
                    AuthUiState(
                        isLoading = false,
                        isSuccess = false,
                        errorMessage = error.message ?: "Registrasi gagal"
                    )
                }
            )
        }
    }

    fun logout() {
        repository.logout()
        uiState = AuthUiState()
    }

    fun resetState() {
        uiState = AuthUiState()
    }
}