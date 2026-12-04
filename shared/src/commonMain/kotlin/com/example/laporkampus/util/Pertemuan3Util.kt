package com.example.laporkampus.util

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (indeks in 0 until kali) {
        aksi(indeks)
    }
}

fun buatContohLaporan(jumlah: Int = 200): List<Laporan> {
    val daftar = mutableListOf<Laporan>()
    val daftarLokasi = listOf(
        "Gedung E Lt. 2",
        "Gedung Kuliah Umum 1",
        "Lab Komputer GK2",
        "Perpustakaan Pusat",
        "Kantin Teknik",
    )
    ulangi(jumlah) { indeks ->
        val nomor = indeks + 1
        val status = when (indeks % 4) {
            0 -> StatusLaporan.Menunggu
            1 -> StatusLaporan.Diproses
            2 -> StatusLaporan.Selesai("Sudah diperbaiki petugas")
            else -> StatusLaporan.Ditolak("Laporan duplikat")
        }
        val lokasi = daftarLokasi[indeks % daftarLokasi.size]
        daftar.add(
            Laporan(
                id = "LAP-${nomor.toString().padStart(3, '0')}",
                judul = "Laporan Fasilitas #$nomor",
                lokasi = lokasi,
                deskripsi = "Keluhan kondisi fasilitas di $lokasi untuk pemeriksaan berkala.",
                urlFoto = if (indeks % 2 == 0) "https://contoh.kampus.ac.id/foto/$nomor.jpg" else null,
                status = status,
                waktu = "${10 + (indeks % 12)}:${((indeks * 5) % 60).toString().padStart(2, '0')}",
                timestamp = 1_700_000_000_000L + (indeks * 60_000L),
            ),
        )
    }
    return daftar
}
