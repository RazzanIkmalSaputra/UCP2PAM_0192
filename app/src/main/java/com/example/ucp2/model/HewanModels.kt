package com.example.ucp2.model

import com.google.gson.annotations.SerializedName

data class Hewan(
    val id: Int = 0,
    val nama: String,
    val jenis: String,
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

data class HewanRequest(
    val nama: String,
    val jenis: String,
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?,
    val harga: Int,
    val status: String
)

data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan>
)

data class HewanSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan? = null
)
