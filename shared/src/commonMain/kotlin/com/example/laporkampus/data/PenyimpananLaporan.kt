package com.example.laporkampus.data

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.util.buatContohLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(buatContohLaporan(200))
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun cariLaporan(id: String): Flow<Laporan?> =
        daftar.map { list -> list.find { it.id == id } }

    fun ubahStatus(id: String, statusBaru: StatusLaporan): Boolean {
        var ditemukan = false
        _daftar.update { list ->
            list.map { item ->
                if (item.id == id) {
                    ditemukan = true
                    item.copy(status = statusBaru)
                } else {
                    item
                }
            }
        }
        return ditemukan
    }

    fun tambah(judul: String, lokasi: String, deskripsi: String): Laporan {
        val saatIni = _daftar.value
        val nomorBaru = saatIni.size + 1
        val timestampBaru = (saatIni.maxOfOrNull { it.timestamp } ?: 1_700_000_000_000L) + 60_000L
        val baru = Laporan(
            id = "LAP-${nomorBaru.toString().padStart(3, '0')}",
            judul = judul.trim(),
            lokasi = lokasi.trim(),
            deskripsi = deskripsi.trim(),
            urlFoto = null,
            status = StatusLaporan.Menunggu,
            waktu = "Baru saja",
            timestamp = timestampBaru,
        )
        _daftar.update { listOf(baru) + it }
        return baru
    }

    fun resetUntukUji(awal: List<Laporan> = buatContohLaporan(10)) {
        _daftar.value = awal
    }

    fun gantiDaftar(daftarBaru: List<Laporan>) {
        _daftar.value = daftarBaru
    }
}
