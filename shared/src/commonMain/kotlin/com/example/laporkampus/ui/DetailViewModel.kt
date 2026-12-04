package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(
    val id: String,
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan,
    scope: CoroutineScope? = null,
) : ViewModel() {

    private val targetScope: CoroutineScope = scope ?: viewModelScope

    val uiState: StateFlow<DetailUiState> = penyimpanan.cariLaporan(id)
        .map { laporan ->
            if (laporan != null) {
                DetailUiState.Ada(laporan)
            } else {
                DetailUiState.TidakDitemukan(id)
            }
        }
        .stateIn(
            scope = targetScope,
            started = SharingStarted.Eagerly,
            initialValue = DetailUiState.Memuat,
        )

    fun ubahStatus(statusBaru: StatusLaporan) {
        penyimpanan.ubahStatus(id, statusBaru)
    }
}
