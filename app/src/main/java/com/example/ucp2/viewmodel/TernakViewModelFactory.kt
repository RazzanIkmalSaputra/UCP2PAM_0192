package com.example.ucp2.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ucp2.network.RetrofitClient
import com.example.ucp2.network.TokenManager
import com.example.ucp2.repository.TernakRepository

class TernakViewModelFactory(context: Context) : ViewModelProvider.Factory {
    private val appContext = context.applicationContext
    private val repository = TernakRepository(
        apiService = RetrofitClient.getApiService(appContext),
        tokenManager = TokenManager(appContext)
    )

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(repository) as T
            }
            modelClass.isAssignableFrom(HewanViewModel::class.java) -> {
                HewanViewModel(repository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}