package com.example.ucp2.network

import com.example.ucp2.model.LoginRequest
import com.example.ucp2.model.LoginResponse
import com.example.ucp2.model.RegisterRequest
import com.example.ucp2.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    // --- AUTH ENDPOINTS ---
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>

}