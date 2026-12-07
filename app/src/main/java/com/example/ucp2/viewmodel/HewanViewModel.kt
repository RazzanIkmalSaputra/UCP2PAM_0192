package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.model.Hewan
import com.example.ucp2.model.HewanRequest
import com.example.ucp2.repository.TernakRepository
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val allHewan: List<Hewan> = emptyList(),
    val filteredHewan: List<Hewan> = emptyList(),
    val searchQuery: String = "",
    val selectedStatusFilter: String = "semua", // "semua", "tersedia", "terjual"
    val selectedHewan: Hewan? = null,
    val actionSuccess: Boolean = false,
    val actionMessage: String? = null,
    val errorMessage: String? = null
)

class HewanViewModel(private val repository: TernakRepository) : ViewModel() {

    var uiState by mutableStateOf(HewanUiState())
        private set

    fun loadAllHewan() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            val result = repository.getAllHewan()
            result.fold(
                onSuccess = { list ->
                    uiState = uiState.copy(
                        isLoading = false,
                        allHewan = list,
                        filteredHewan = applyFilter(
                            list,
                            uiState.searchQuery,
                            uiState.selectedStatusFilter
                        )
                    )
                },
                onFailure = { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Gagal memuat data hewan"
                    )
                }
            )
        }
    }

    fun onSearchQueryChange(query: String) {
        uiState = uiState.copy(
            searchQuery = query,
            filteredHewan = applyFilter(uiState.allHewan, query, uiState.selectedStatusFilter)
        )
    }

    fun onStatusFilterChange(status: String) {
        uiState = uiState.copy(
            selectedStatusFilter = status,
            filteredHewan = applyFilter(uiState.allHewan, uiState.searchQuery, status)
        )
    }

    private fun applyFilter(list: List<Hewan>, query: String, statusFilter: String): List<Hewan> {
        return list.filter { hewan ->
            val matchesQuery = query.isBlank() ||
                    hewan.nama.contains(query, ignoreCase = true) ||
                    hewan.jenis.contains(query, ignoreCase = true)
            val matchesStatus = statusFilter == "semua" ||
                    hewan.status.equals(statusFilter, ignoreCase = true)
            matchesQuery && matchesStatus
        }
    }

    fun loadHewanById(id: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null, selectedHewan = null)
            val result = repository.getHewanById(id)
            result.fold(
                onSuccess = { hewan ->
                    uiState = uiState.copy(isLoading = false, selectedHewan = hewan)
                },
                onFailure = { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Hewan tidak ditemukan"
                    )
                }
            )
        }
    }

    fun createHewan(
        nama: String,
        jenis: String,
        tanggalLahir: String,
        hargaText: String,
        status: String
    ) {
        val hargaInt = hargaText.toIntOrNull()
        if (nama.isBlank() || jenis.isBlank() || hargaInt == null || hargaInt <= 0) {
            uiState = uiState.copy(errorMessage = "Nama, jenis, dan harga valid wajib diisi")
            return
        }

        val request = HewanRequest(
            nama = nama.trim(),
            jenis = jenis.trim(),
            tanggalLahir = tanggalLahir.trim().ifEmpty { null },
            harga = hargaInt,
            status = status
        )

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null, actionSuccess = false)
            val result = repository.createHewan(request)
            result.fold(
                onSuccess = { msg ->
                    uiState = uiState.copy(
                        isLoading = false,
                        actionSuccess = true,
                        actionMessage = msg
                    )
                    loadAllHewan()
                },
                onFailure = { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Gagal menambahkan hewan"
                    )
                }
            )
        }
    }

    fun updateHewan(
        id: Int,
        nama: String,
        jenis: String,
        tanggalLahir: String,
        hargaText: String,
        status: String
    ) {
        val hargaInt = hargaText.toIntOrNull()
        if (nama.isBlank() || jenis.isBlank() || hargaInt == null || hargaInt <= 0) {
            uiState = uiState.copy(errorMessage = "Nama, jenis, dan harga valid wajib diisi")
            return
        }

        val request = HewanRequest(
            nama = nama.trim(),
            jenis = jenis.trim(),
            tanggalLahir = tanggalLahir.trim().ifEmpty { null },
            harga = hargaInt,
            status = status
        )

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null, actionSuccess = false)
            val result = repository.updateHewan(id, request)
            result.fold(
                onSuccess = { msg ->
                    uiState = uiState.copy(
                        isLoading = false,
                        actionSuccess = true,
                        actionMessage = msg
                    )
                    loadAllHewan()
                },
                onFailure = { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Gagal mengubah data hewan"
                    )
                }
            )
        }
    }

    fun deleteHewan(id: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null, actionSuccess = false)
            val result = repository.deleteHewan(id)
            result.fold(
                onSuccess = { msg ->
                    uiState = uiState.copy(
                        isLoading = false,
                        actionSuccess = true,
                        actionMessage = msg
                    )
                    loadAllHewan()
                },
                onFailure = { error ->
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Gagal menghapus data hewan"
                    )
                }
            )
        }
    }

    fun clearActionStatus() {
        uiState = uiState.copy(actionSuccess = false, actionMessage = null, errorMessage = null)
    }
}