package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import com.example.laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FormLaporanViewModel(
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan,
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(nilai: String) {
        _uiState.update {
            it.copy(judul = nilai, pesanGalat = null, berhasilDikirim = false)
        }
    }

    fun ubahLokasi(nilai: String) {
        _uiState.update {
            it.copy(lokasi = nilai, pesanGalat = null, berhasilDikirim = false)
        }
    }

    fun ubahDeskripsi(nilai: String) {
        _uiState.update {
            it.copy(deskripsi = nilai, pesanGalat = null, berhasilDikirim = false)
        }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun tandaiSelesaiDiproses() {
        _uiState.update { it.copy(berhasilDikirim = false) }
    }

    fun kirim(onBerhasil: () -> Unit = {}) {
        val saatIni = _uiState.value
        if (!saatIni.bisaKirim) {
            _uiState.update {
                it.copy(
                    pesanGalat = saatIni.galatJudul
                        ?: "Lengkapi judul (min. 3 huruf), lokasi, dan deskripsi",
                )
            }
            return
        }

        _uiState.update { it.copy(sedangMengirim = true, pesanGalat = null) }
        penyimpanan.tambah(
            judul = saatIni.judul,
            lokasi = saatIni.lokasi,
            deskripsi = saatIni.deskripsi,
        )
        _uiState.value = FormLaporanUiState(berhasilDikirim = true)
        onBerhasil()
    }
}
