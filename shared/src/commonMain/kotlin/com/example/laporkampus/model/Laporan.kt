package com.example.laporkampus.model

sealed class StatusLaporan {
    data object Menunggu : StatusLaporan()
    data object Diproses : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

data class Laporan(
    val id: String,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
    val urlFoto: String? = null,
    val status: StatusLaporan = StatusLaporan.Menunggu,
    val waktu: String = "Baru saja",
    val timestamp: Long = 0L,
)

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Menunggu -> "Menunggu"
    StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "[$id] $judul (${status.label()})"

fun Laporan.adaFoto(): Boolean = !urlFoto.isNullOrBlank()

fun List<Laporan>.laporanBelumSelesaiTerbaru(): List<Laporan> =
    filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.timestamp }
