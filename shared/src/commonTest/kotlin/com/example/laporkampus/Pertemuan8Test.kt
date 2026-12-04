package com.example.laporkampus

import com.example.laporkampus.platform.Gedung
import com.example.laporkampus.platform.NotifikasiPemesananPalsu
import com.example.laporkampus.platform.PemberitahuPalsu
import com.example.laporkampus.platform.gedungTerdekat
import com.example.laporkampus.platform.vibrate
import kotlin.test.Test
import kotlin.test.assertEquals

class Pertemuan8Test {

    @Test
    fun gedungTerdekatDenganEmpatGedung() {
        val tigaGedung = listOf(
            Gedung("Gedung A", 0.0, 0.0),
            Gedung("Gedung C", 2.0, 1.0),
            Gedung("Gedung E", 8.0, 6.0),
        )
        assertEquals("Gedung C", gedungTerdekat(4.2, 2.8, tigaGedung)?.nama)

        val empatGedung = tigaGedung + Gedung("Gedung F", 4.0, 3.0)
        val terdekat = gedungTerdekat(4.2, 2.8, empatGedung)
        println("GEDUNG_TERDEKAT_4=${terdekat?.nama}")
        assertEquals("Gedung F", terdekat?.nama)
    }

    @Test
    fun pemberitahuPalsuMenyimpanPesanKeMutableList() {
        val palsu = PemberitahuPalsu()
        palsu.kirim("Laporan Baru", "Lampu kelas mati")
        palsu.kirim("Status Diubah", "Laporan selesai ditangani")

        assertEquals(
            listOf(
                "Laporan Baru: Lampu kelas mati",
                "Status Diubah: Laporan selesai ditangani",
            ),
            palsu.pesanTerkirim,
        )
    }

    @Test
    fun notifikasiPemesananPalsuMenjadwalkanDanMembatalkan() {
        val notif = NotifikasiPemesananPalsu()
        notif.jadwalkanPengingat(19, "Lapangan Futsal A", "19:00")
        notif.jadwalkanPengingat(20, "Lapangan Badminton B", "20:00")
        assertEquals(2, notif.riwayat.size)

        notif.batalkanPengingat(19)
        assertEquals(listOf("JADWAL#20: Lapangan Badminton B (20:00)"), notif.riwayat)
    }

    @Test
    fun vibrateBerjalanAmanDiJvm() {
        vibrate()
    }
}
