package com.example.ucp2.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class UserData(
    val id: String,
    val username: String,
    val email: String? = null
)
