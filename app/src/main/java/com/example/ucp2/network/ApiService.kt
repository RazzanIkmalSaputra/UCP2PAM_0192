package com.example.ucp2.network

import com.example.ucp2.model.HewanListResponse
import com.example.ucp2.model.HewanRequest
import com.example.ucp2.model.HewanSingleResponse
import com.example.ucp2.model.LoginRequest
import com.example.ucp2.model.LoginResponse
import com.example.ucp2.model.RegisterRequest
import com.example.ucp2.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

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

    // --- HEWAN CRUD ENDPOINTS (Diproteksi JWT via AuthInterceptor) ---
    @GET("hewan")
    suspend fun getAllHewan(): Response<HewanListResponse>

    @GET("hewan/{id}")
    suspend fun getHewanById(
        @Path("id") id: Int
    ): Response<HewanSingleResponse>

    @POST("hewan")
    suspend fun createHewan(
        @Body request: HewanRequest
    ): Response<HewanSingleResponse>

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): Response<HewanSingleResponse>

    @DELETE("hewan/{id}")
    suspend fun deleteHewan(
        @Path("id") id: Int
    ): Response<HewanSingleResponse>
}