package com.example.ucp2.network

import com.example.ucp2.model.LoginRequest
import com.example.ucp2.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    // --- AUTH ENDPOINTS ---
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

}