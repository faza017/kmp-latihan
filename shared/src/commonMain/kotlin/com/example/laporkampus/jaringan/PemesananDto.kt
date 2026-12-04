package com.example.laporkampus.jaringan

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * DTO untuk entitas utama tema kelompok 19 (Pemesanan Lapangan Olahraga).
 */
@Serializable
data class PemesananDto(
    val id: Int,
    @SerialName("nama_pemesan") val namaPemesan: String,
    @SerialName("nama_lapangan") val namaLapangan: String,
    val tanggal: String,
    @SerialName("jam_mulai") val jamMulai: String,
    @SerialName("durasi_jam") val durasiJam: Int,
    @SerialName("total_harga") val totalHarga: Int,
    val status: String,
    @SerialName("catatan_tambahan") val catatanTambahan: String? = null,
)
