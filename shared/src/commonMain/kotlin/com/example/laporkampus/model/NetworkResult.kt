package com.example.laporkampus.model

sealed class NetworkResult<out T> {
    data object Loading : NetworkResult<Nothing>()
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val pesan: String, val penyebab: Throwable? = null) : NetworkResult<Nothing>()
}

fun <T> tanganiHasil(hasil: NetworkResult<T>): String = when (hasil) {
    NetworkResult.Loading -> "Sedang memuat data..."
    is NetworkResult.Success -> "Berhasil: ${hasil.data}"
    is NetworkResult.Error -> "Gagal: ${hasil.pesan}"
}
