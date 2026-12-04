package com.example.laporkampus

import com.example.laporkampus.model.Produk
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.model.laporanBelumSelesaiTerbaru
import com.example.laporkampus.model.namaProdukDiAtas
import com.example.laporkampus.util.buatContohLaporan
import com.example.laporkampus.util.ulangi
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Pertemuan3Test {

    @Test
    fun ulangiMemanggilLambdaSebanyakKali() {
        val indeksTercatat = mutableListOf<Int>()
        ulangi(5) { i -> indeksTercatat.add(i) }
        assertEquals(listOf(0, 1, 2, 3, 4), indeksTercatat)
    }

    @Test
    fun buatContohLaporan200DanFilterBelumSelesaiTerbaru() {
        val semua = buatContohLaporan(200)
        assertEquals(200, semua.size)

        val belumSelesai = semua.laporanBelumSelesaiTerbaru()
        assertEquals(150, belumSelesai.size)
        assertTrue(belumSelesai.none { it.status is StatusLaporan.Selesai })
        assertTrue(belumSelesai.first().timestamp > belumSelesai.last().timestamp)
    }

    @Test
    fun produkDiAtasBatasTermurahDulu() {
        val daftar = listOf(
            Produk("Air Mineral", 5_000),
            Produk("Sewa Sepatu", 35_000),
            Produk("Sewa Lapangan Futsal", 120_000),
            Produk("Rompi Tim", 25_000),
            Produk("Minuman Isotonik", 12_000),
        )
        val hasil = namaProdukDiAtas(daftar, 20_000)
        assertEquals(
            listOf("Rompi Tim", "Sewa Sepatu", "Sewa Lapangan Futsal"),
            hasil,
        )
    }
}
