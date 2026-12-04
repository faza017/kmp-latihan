package com.example.laporkampus.platform

/**
 * Kontrak fitur platform kelompok tema 19 (Pemesanan Lapangan Olahraga): Notifikasi pengingat jadwal.
 */
interface NotifikasiPemesanan {
    fun jadwalkanPengingat(idPemesanan: Int, namaLapangan: String, waktuMain: String)
    fun batalkanPengingat(idPemesanan: Int)
}

class NotifikasiPemesananPalsu : NotifikasiPemesanan {
    val riwayat: MutableList<String> = mutableListOf()

    override fun jadwalkanPengingat(idPemesanan: Int, namaLapangan: String, waktuMain: String) {
        riwayat.add("JADWAL#$idPemesanan: $namaLapangan ($waktuMain)")
    }

    override fun batalkanPengingat(idPemesanan: Int) {
        riwayat.removeAll { it.startsWith("JADWAL#$idPemesanan:") }
    }
}
