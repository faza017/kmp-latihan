package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.jaringan.pesanUntuk
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan(),
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan,
    scope: CoroutineScope? = null,
    muatOtomatis: Boolean = true,
) : ViewModel() {

    private val targetScope: CoroutineScope = scope ?: viewModelScope
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    private var sudahBerhasil = false

    init {
        targetScope.launch {
            penyimpanan.daftar.drop(1).collect { list ->
                if (sudahBerhasil) {
                    _uiState.value = if (list.isEmpty()) {
                        DaftarUiState.Kosong
                    } else {
                        DaftarUiState.Berhasil(list)
                    }
                }
            }
        }
        if (muatOtomatis) {
            muatUlang()
        }
    }

    fun muatUlang() {
        sudahBerhasil = false
        _uiState.value = DaftarUiState.Memuat
        targetScope.launch {
            sumber.muatSemua()
                .onSuccess { list ->
                    sudahBerhasil = true
                    _uiState.value = if (list.isEmpty()) {
                        DaftarUiState.Kosong
                    } else {
                        DaftarUiState.Berhasil(list)
                    }
                }
                .onFailure { galat ->
                    sudahBerhasil = false
                    _uiState.value = DaftarUiState.Gagal(pesanUntuk(galat))
                }
        }
    }
}
