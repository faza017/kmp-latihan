package com.example.laporkampus.ui

import com.example.laporkampus.model.Laporan

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: String) : DetailUiState
}
