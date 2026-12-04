package com.example.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.laporkampus.db.LaporDatabase
import com.example.laporkampus.db.LaporanEntity
import com.example.laporkampus.jaringan.LaporanApi
import com.example.laporkampus.jaringan.keLaporan
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class DrafForm(
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
)

class SumberLaporanOffline(
    private val database: LaporDatabase,
    private val api: LaporanApi = LaporanApi(),
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        database.laporanQueries
            .semua()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { baris -> baris.map { it.keDomain() } }

    fun ambilSemuaSekali(): List<Laporan> =
        database.laporanQueries.semua().executeAsList().map { it.keDomain() }

    fun cariById(id: String): Laporan? =
        database.laporanQueries.byId(id).executeAsOneOrNull()?.keDomain()

    fun simpanLokal(laporan: Laporan) {
        val (statusTipe, statusCatatan) = when (val s = laporan.status) {
            StatusLaporan.Menunggu -> "MENUNGGU" to null
            StatusLaporan.Diproses -> "DIPROSES" to null
            is StatusLaporan.Selesai -> "SELESAI" to s.catatan
            is StatusLaporan.Ditolak -> "DITOLAK" to s.alasan
        }
        database.laporanQueries.simpan(
            id = laporan.id,
            judul = laporan.judul,
            lokasi = laporan.lokasi,
            deskripsi = laporan.deskripsi,
            urlFoto = laporan.urlFoto,
            statusTipe = statusTipe,
            statusCatatan = statusCatatan,
            waktu = laporan.waktu,
            timestamp = laporan.timestamp,
        )
    }

    /**
     * Offline-first refresh: ambil data jaringan dulu sebelum mengganti isi database lokal.
     * Jika mode pesawat / jaringan gagal, data lama di SQLite tetap utuh.
     */
    suspend fun segarkan(): Result<Unit> = try {
        val terbaru = api.ambilSemua().take(20).map { it.keLaporan() }
        database.transaction {
            database.laporanQueries.hapusSemua()
            terbaru.forEach { laporan -> simpanLokal(laporan) }
        }
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }

    fun ambilDraf(): DrafForm? {
        val entitas = database.drafQueries.ambilDraf().executeAsOneOrNull() ?: return null
        return DrafForm(
            judul = entitas.judul,
            lokasi = entitas.lokasi,
            deskripsi = entitas.deskripsi,
        )
    }

    fun simpanDraf(
        judul: String,
        lokasi: String,
        deskripsi: String,
        diperbaruiPada: Long = 0L,
    ) {
        if (judul.isEmpty() && lokasi.isEmpty() && deskripsi.isEmpty()) {
            database.drafQueries.hapusDraf()
            return
        }
        database.drafQueries.simpanDraf(
            judul = judul,
            lokasi = lokasi,
            deskripsi = deskripsi,
            diperbaruiPada = diperbaruiPada,
        )
    }

    fun hapusDraf() {
        database.drafQueries.hapusDraf()
    }
}

private fun LaporanEntity.keDomain(): Laporan {
    val status = when (statusTipe) {
        "DIPROSES" -> StatusLaporan.Diproses
        "SELESAI" -> StatusLaporan.Selesai(statusCatatan ?: "Selesai")
        "DITOLAK" -> StatusLaporan.Ditolak(statusCatatan ?: "Ditolak")
        else -> StatusLaporan.Menunggu
    }
    return Laporan(
        id = id,
        judul = judul,
        lokasi = lokasi,
        deskripsi = deskripsi,
        urlFoto = urlFoto,
        status = status,
        waktu = waktu,
        timestamp = timestamp,
    )
}
