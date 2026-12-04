package com.example.laporkampus.data

import com.example.laporkampus.model.PemesananLapangan

interface SumberKirimLaporan {
    suspend fun kirim(
        judul: String,
        lokasi: String,
        deskripsi: String,
    ): Result<String>
}

class SumberLaporanPalsuUji(
    var gagal: Boolean = false,
    var pesanGagal: String = "Koneksi terputus",
) : SumberKirimLaporan {
    val terkirim: MutableList<Triple<String, String, String>> = mutableListOf()

    override suspend fun kirim(
        judul: String,
        lokasi: String,
        deskripsi: String,
    ): Result<String> {
        if (gagal) {
            return Result.failure(IllegalStateException(pesanGagal))
        }
        terkirim.add(Triple(judul, lokasi, deskripsi))
        return Result.success("Laporan terkirim")
    }
}

/**
 * Fake sumber data untuk tema kelompok 19 (Pemesanan Lapangan Olahraga)
 * dengan mode gagal yang bisa diatur untuk pengujian unit test.
 */
class SumberPemesananUji(
    var gagal: Boolean = false,
    var pesanGagal: String = "Gagal memuat data pemesanan",
) {
    private val data = mutableListOf(
        PemesananLapangan(
            id = "ORD-001",
            namaPemesan = "M Faza Prasetyo",
            namaLapangan = "Lapangan Futsal A",
            tanggal = "2026-12-06",
            jamMulai = "19:00",
            durasiJam = 2,
            totalHarga = 200_000,
        ),
    )

    suspend fun ambilSemua(): Result<List<PemesananLapangan>> =
        if (gagal) Result.failure(IllegalStateException(pesanGagal))
        else Result.success(data.toList())

    suspend fun simpan(item: PemesananLapangan): Result<Unit> {
        if (gagal) return Result.failure(IllegalStateException(pesanGagal))
        data.add(0, item)
        return Result.success(Unit)
    }
}
