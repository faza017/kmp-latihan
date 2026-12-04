package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.ai.AsistenLaporan
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.jaringan.pesanUntuk
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(
    private val asisten: AsistenLaporan = AsistenPalsu(),
    scope: CoroutineScope? = null,
) : ViewModel() {

    private val targetScope: CoroutineScope? = scope

    private val _deskripsi = MutableStateFlow("")
    val deskripsi: StateFlow<String> = _deskripsi.asStateFlow()

    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Awal)
    val uiState: StateFlow<AsistenUiState> = _uiState.asStateFlow()

    fun ubahDeskripsi(nilai: String) {
        _deskripsi.value = nilai
    }

    fun mintaSaran() {
        val teks = _deskripsi.value.trim()
        if (teks.isBlank()) {
            _uiState.value = AsistenUiState.Gagal("Tuliskan deskripsi masalah terlebih dahulu.")
            return
        }

        _uiState.value = AsistenUiState.Memuat
        (targetScope ?: viewModelScope).launch {
            asisten.sarankan(teks)
                .onSuccess { saran ->
                    _uiState.value = AsistenUiState.Berhasil(saran)
                }
                .onFailure { galat ->
                    _uiState.value = AsistenUiState.Gagal(pesanUntuk(galat))
                }
        }
    }

    fun reset() {
        _uiState.value = AsistenUiState.Awal
    }
}
