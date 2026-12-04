package com.example.laporkampus.data

import com.example.laporkampus.jaringan.BuatLaporanRequest
import com.example.laporkampus.jaringan.LaporanApi
import com.example.laporkampus.jaringan.keLaporan
import com.example.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException

class SumberLaporanJaringan(
    private val api: LaporanApi = LaporanApi(),
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan,
) : SumberKirimLaporan {
    suspend fun muatSemua(): Result<List<Laporan>> = try {
        val hasil = api.ambilSemua().take(20).map { it.keLaporan() }
        penyimpanan.gantiDaftar(hasil)
        Result.success(hasil)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }

    suspend fun ambilSatu(id: Int): Result<Laporan> = try {
        Result.success(api.ambilSatu(id).keLaporan())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }

    override suspend fun kirim(
        judul: String,
        lokasi: String,
        deskripsi: String,
    ): Result<String> = try {
        api.kirim(
            BuatLaporanRequest(
                title = judul.trim(),
                body = "${lokasi.trim()} - ${deskripsi.trim()}",
            ),
        )
        penyimpanan.tambah(judul = judul, lokasi = lokasi, deskripsi = deskripsi)
        Result.success("Laporan terkirim")
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }
}
