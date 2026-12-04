package com.example.laporkampus.model

/**
 * Entitas utama tema kelompok 19: Pemesanan Lapangan Olahraga.
 * Kolom nullable (`?`) menandai data opsional yang boleh kosong saat pemesanan dibuat.
 */
data class PemesananLapangan(
    val id: String,
    val namaPemesan: String,
    val namaLapangan: String,
    val tanggal: String,
    val jamMulai: String,
    val durasiJam: Int,
    val totalHarga: Int,
    val catatan: String? = null,         // boleh kosong: permintaan khusus pemesan
    val kodePromo: String? = null,       // boleh kosong: tidak selalu memakai voucher
    val buktiBayarUrl: String? = null,   // boleh kosong: belum ada sebelum pembayaran diunggah
)
