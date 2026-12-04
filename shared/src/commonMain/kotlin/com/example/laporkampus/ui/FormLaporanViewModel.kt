package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.data.SumberLaporanOffline
import com.example.laporkampus.jaringan.pesanUntuk
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan,
    private val sumberJaringan: SumberLaporanJaringan? = null,
    scope: CoroutineScope? = null,
    private val sumberOffline: SumberLaporanOffline? = null,
) : ViewModel() {

    private val targetScope: CoroutineScope? = scope
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        val drafTersimpan = sumberOffline?.ambilDraf()
        if (drafTersimpan != null) {
            _uiState.update {
                it.copy(
                    judul = drafTersimpan.judul,
                    lokasi = drafTersimpan.lokasi,
                    deskripsi = drafTersimpan.deskripsi,
                )
            }
        }
    }

    private fun simpanDrafSekarang() {
        val s = _uiState.value
        sumberOffline?.simpanDraf(
            judul = s.judul,
            lokasi = s.lokasi,
            deskripsi = s.deskripsi,
        )
    }

    fun ubahJudul(nilai: String) {
        _uiState.update {
            it.copy(judul = nilai, pesanGalat = null, berhasilDikirim = false, pesanSukses = null)
        }
        simpanDrafSekarang()
    }

    fun ubahLokasi(nilai: String) {
        _uiState.update {
            it.copy(lokasi = nilai, pesanGalat = null, berhasilDikirim = false, pesanSukses = null)
        }
        simpanDrafSekarang()
    }

    fun ubahDeskripsi(nilai: String) {
        _uiState.update {
            it.copy(deskripsi = nilai, pesanGalat = null, berhasilDikirim = false, pesanSukses = null)
        }
        simpanDrafSekarang()
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
        sumberOffline?.hapusDraf()
    }

    fun tandaiSelesaiDiproses() {
        _uiState.update { it.copy(berhasilDikirim = false, pesanSukses = null) }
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

        val sumber = sumberJaringan
        if (sumber == null) {
            _uiState.update { it.copy(sedangMengirim = true, pesanGalat = null) }
            penyimpanan.tambah(
                judul = saatIni.judul,
                lokasi = saatIni.lokasi,
                deskripsi = saatIni.deskripsi,
            )
            sumberOffline?.hapusDraf()
            _uiState.value = FormLaporanUiState(
                berhasilDikirim = true,
                pesanSukses = "Laporan terkirim",
            )
            onBerhasil()
            return
        }

        _uiState.update { it.copy(sedangMengirim = true, pesanGalat = null, pesanSukses = null) }
        (targetScope ?: viewModelScope).launch {
            sumber.kirim(
                judul = saatIni.judul,
                lokasi = saatIni.lokasi,
                deskripsi = saatIni.deskripsi,
            ).onSuccess { pesan ->
                if (pesan == "Laporan terkirim") {
                    sumberOffline?.hapusDraf()
                    _uiState.value = FormLaporanUiState(
                        berhasilDikirim = true,
                        pesanSukses = pesan,
                    )
                    onBerhasil()
                } else {
                    _uiState.update {
                        it.copy(sedangMengirim = false, pesanGalat = pesan)
                    }
                }
            }.onFailure { galat ->
                _uiState.update {
                    it.copy(
                        sedangMengirim = false,
                        pesanGalat = pesanUntuk(galat),
                    )
                }
            }
        }
    }
}
