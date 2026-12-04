package com.example.laporkampus.jaringan

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val userId: Int = 1,
    val title: String,
    val body: String,
)

@Serializable
data class BuatLaporanRequest(
    val title: String,
    val body: String,
    val userId: Int = 1,
)

fun LaporanDto.keLaporan(): Laporan {
    val status = when (id % 3) {
        0 -> StatusLaporan.Selesai("Sudah ditindaklanjuti")
        1 -> StatusLaporan.Menunggu
        else -> StatusLaporan.Diproses
    }
    return Laporan(
        id = "LAP-${id.toString().padStart(3, '0')}",
        judul = title.replaceFirstChar { it.uppercase() },
        lokasi = "Gedung Kampus #$userId",
        deskripsi = body.replace('\n', ' '),
        urlFoto = if (id % 2 == 0) "https://contoh.kampus.ac.id/foto/$id.jpg" else null,
        status = status,
        waktu = "Dari Server",
        timestamp = 1_700_000_000_000L + (id * 60_000L),
    )
}
