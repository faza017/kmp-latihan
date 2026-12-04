package com.example.laporkampus.jaringan

import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ResponseException
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

fun pesanUntuk(galat: Throwable): String = when (galat) {
    is ResponseException -> artiStatus(galat.response.status.value)
    is HttpRequestTimeoutException -> "Koneksi lambat atau waktu tunggu habis."
    is UnresolvedAddressException -> "Tidak ada koneksi internet. Periksa jaringan atau mode pesawat."
    is IOException -> "Gagal terhubung ke server. Periksa koneksi internet Anda."
    is SerializationException -> "Format data dari server tidak sesuai."
    else -> galat.message ?: "Terjadi kesalahan jaringan."
}
