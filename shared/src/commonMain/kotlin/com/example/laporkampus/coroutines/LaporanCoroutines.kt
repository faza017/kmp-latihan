package com.example.laporkampus.coroutines

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

suspend fun ambilProfil(jedaMs: Long = 1000L): String {
    delay(jedaMs)
    return "M Faza Prasetyo (124140204)"
}

suspend fun ambilRiwayat(jedaMs: Long = 1500L): List<String> {
    delay(jedaMs)
    return listOf("LAP-001: Lampu kelas mati", "LAP-002: Proyektor buram")
}

suspend fun muatBerurutan(
    jedaProfilMs: Long = 1000L,
    jedaRiwayatMs: Long = 1500L,
): Pair<String, List<String>> {
    val profil = ambilProfil(jedaProfilMs)
    val riwayat = ambilRiwayat(jedaRiwayatMs)
    return profil to riwayat
}

suspend fun muatBersamaan(
    jedaProfilMs: Long = 1000L,
    jedaRiwayatMs: Long = 1500L,
): Pair<String, List<String>> = coroutineScope {
    val deferredProfil = async { ambilProfil(jedaProfilMs) }
    val deferredRiwayat = async { ambilRiwayat(jedaRiwayatMs) }
    deferredProfil.await() to deferredRiwayat.await()
}

suspend fun muatAsyncLangsungAwait(
    jedaProfilMs: Long = 1000L,
    jedaRiwayatMs: Long = 800L,
): Pair<String, List<String>> = coroutineScope {
    val profil = async { ambilProfil(jedaProfilMs) }.await()
    val riwayat = async { ambilRiwayat(jedaRiwayatMs) }.await()
    profil to riwayat
}

suspend fun muatDetail(idLaporan: String): Laporan = withContext(Dispatchers.IO) {
    delay(300L)
    Laporan(
        id = idLaporan,
        judul = "Lampu Ruang Kuliah Padam",
        lokasi = "Gedung E Lt. 2",
        deskripsi = "Dua lampu utama di bagian depan kelas tidak menyala sejak pagi.",
        urlFoto = "https://contoh.kampus.ac.id/foto/$idLaporan.jpg",
        status = StatusLaporan.Diproses,
    )
}
