package com.example.laporkampus.ui

import com.example.laporkampus.ai.SaranLaporan

sealed interface AsistenUiState {
    data object Awal : AsistenUiState
    data object Memuat : AsistenUiState
    data class Berhasil(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
