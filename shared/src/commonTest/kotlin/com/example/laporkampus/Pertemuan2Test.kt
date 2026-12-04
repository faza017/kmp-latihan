package com.example.laporkampus

import com.example.laporkampus.coroutines.muatAsyncLangsungAwait
import com.example.laporkampus.coroutines.muatBersamaan
import com.example.laporkampus.coroutines.muatBerurutan
import com.example.laporkampus.coroutines.muatDetail
import com.example.laporkampus.flow.SumberLaporanPalsu
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.NetworkResult
import com.example.laporkampus.model.PemesananLapangan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.model.adaFoto
import com.example.laporkampus.model.label
import com.example.laporkampus.model.ringkas
import com.example.laporkampus.model.tanganiHasil
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.measureTime

class Pertemuan2Test {

    @Test
    fun bagian1_modelDanNullSafety() {
        val menunggu = StatusLaporan.Menunggu
        val diproses = StatusLaporan.Diproses
        val selesai = StatusLaporan.Selesai("Sudah diganti")
        val ditolak = StatusLaporan.Ditolak("Foto tidak jelas")

        assertEquals("Menunggu", menunggu.label())
        assertEquals("Diproses", diproses.label())
        assertEquals("Selesai: Sudah diganti", selesai.label())
        assertEquals("Ditolak: Foto tidak jelas", ditolak.label())

        val laporanTanpaFoto = Laporan(
            id = "LAP-01",
            judul = "AC Mati",
            lokasi = "Ruang E201",
            deskripsi = "AC tidak dingin",
            urlFoto = null,
            status = ditolak,
        )
        val laporanKosongFoto = laporanTanpaFoto.copy(urlFoto = "   ")
        val laporanDenganFoto = laporanTanpaFoto.copy(urlFoto = "https://example.com/foto.jpg")

        assertEquals("[LAP-01] AC Mati (Ditolak: Foto tidak jelas)", laporanTanpaFoto.ringkas())
        assertFalse(laporanTanpaFoto.adaFoto())
        assertFalse(laporanKosongFoto.adaFoto())
        assertTrue(laporanDenganFoto.adaFoto())

        val booking = PemesananLapangan(
            id = "ORD-19",
            namaPemesan = "M Faza Prasetyo",
            namaLapangan = "Lapangan Futsal A",
            tanggal = "2026-12-05",
            jamMulai = "19:00",
            durasiJam = 2,
            totalHarga = 200_000,
        )
        assertNull(booking.catatan)
        assertNull(booking.kodePromo)
        assertNull(booking.buktiBayarUrl)
    }

    @Test
    fun bagian2_coroutinesTimingDanWithContextIO() = runBlocking {
        val durasiBerurutan = measureTime {
            muatBerurutan(1000L, 1500L)
        }.inWholeMilliseconds

        val durasiBersamaan = measureTime {
            muatBersamaan(1000L, 1500L)
        }.inWholeMilliseconds

        val durasiLangsungAwait = measureTime {
            muatAsyncLangsungAwait(1000L, 800L)
        }.inWholeMilliseconds

        println("TIMING_BERURUTAN_MS=$durasiBerurutan")
        println("TIMING_BERSAMAAN_MS=$durasiBersamaan")
        println("TIMING_ASYNC_LANGSUNG_AWAIT_MS=$durasiLangsungAwait")

        assertTrue(durasiBerurutan >= 2400L, "Berurutan harus >= 2400 ms, aktual=$durasiBerurutan")
        assertTrue(durasiBersamaan in 1400L..2100L, "Bersamaan harus ~1500 ms, aktual=$durasiBersamaan")
        assertTrue(durasiLangsungAwait >= 1700L, "Langsung await harus >= 1700 ms, aktual=$durasiLangsungAwait")

        val detail = muatDetail("LAP-001")
        assertEquals("LAP-001", detail.id)
        assertTrue(detail.adaFoto())
    }

    @Test
    fun bagian3_flowCollectDuaKaliFilterMapDanPantau() = runBlocking {
        val aliran = SumberLaporanPalsu.aliranStatus(300L)
        val hasil1 = mutableListOf<String>()
        val hasil2 = mutableListOf<String>()

        val lama1 = measureTime {
            aliran.collect { status ->
                val teks = status.label()
                hasil1.add(teks)
                println("COLLECT_1: $teks")
            }
        }.inWholeMilliseconds

        val lama2 = measureTime {
            aliran.collect { status ->
                val teks = status.label()
                hasil2.add(teks)
                println("COLLECT_2: $teks")
            }
        }.inWholeMilliseconds

        println("FLOW_COLLECT1_MS=$lama1")
        println("FLOW_COLLECT2_MS=$lama2")
        println("FLOW_TOTAL_MS=${lama1 + lama2}")

        val expected = listOf("Menunggu", "Diproses", "Selesai: Lampu sudah diganti")
        assertEquals(expected, hasil1)
        assertEquals(expected, hasil2)
        assertTrue(lama1 >= 800L && lama2 >= 800L)

        val labelAktif = SumberLaporanPalsu.aliranLabelAktif(50L).toList()
        assertEquals(listOf("Diproses", "Selesai: Lampu sudah diganti"), labelAktif)

        val laporanAwal = Laporan(
            id = "LAP-77",
            judul = "Kran Air Bocor",
            lokasi = "Toilet Gedung D",
            deskripsi = "Air mengalir terus",
        )
        val pantauan = SumberLaporanPalsu.pantau(laporanAwal, 50L).toList()
        assertEquals(3, pantauan.size)
        assertEquals(StatusLaporan.Menunggu, pantauan[0].status)
        assertEquals(StatusLaporan.Diproses, pantauan[1].status)
        assertTrue(pantauan[2].status is StatusLaporan.Selesai)
        assertTrue(pantauan.all { it.id == "LAP-77" && it.judul == "Kran Air Bocor" })
    }

    @Test
    fun bagian4_networkResultWhen() {
        assertEquals("Sedang memuat data...", tanganiHasil(NetworkResult.Loading))
        assertEquals("Berhasil: OK", tanganiHasil(NetworkResult.Success("OK")))
        assertEquals("Gagal: Timeout", tanganiHasil(NetworkResult.Error("Timeout")))
    }
}
