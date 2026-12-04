package com.example.laporkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.laporkampus.data.SumberLaporanOffline
import com.example.laporkampus.db.DriverFactory
import com.example.laporkampus.db.LaporDatabase
import com.example.laporkampus.jaringan.LaporanApi
import com.example.laporkampus.jaringan.buatClient
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class Pertemuan7Test {

    @Test
    fun simpanDuaKaliDanExecuteAsList() {
        val driver = DriverFactory(JdbcSqliteDriver.IN_MEMORY).createDriver()
        try {
            val db = LaporDatabase(driver)
            db.laporanQueries.simpan(
                id = "LAP-101",
                judul = "AC Ruang E101 Mati",
                lokasi = "Gedung E",
                deskripsi = "AC tidak menyala sejak pagi",
                urlFoto = null,
                statusTipe = "MENUNGGU",
                statusCatatan = null,
                waktu = "08:00",
                timestamp = 1_000L,
            )
            db.laporanQueries.simpan(
                id = "LAP-102",
                judul = "Proyektor GKU Buram",
                lokasi = "GKU 1",
                deskripsi = "Lampu proyektor mulai redup",
                urlFoto = "https://contoh.ac.id/102.jpg",
                statusTipe = "DIPROSES",
                statusCatatan = null,
                waktu = "09:15",
                timestamp = 2_000L,
            )

            val hasil = db.laporanQueries.semua().executeAsList()
            println("EXECUTE_AS_LIST=$hasil")
            assertEquals(2, hasil.size)
            assertEquals("LAP-102", hasil[0].id)
            assertEquals("LAP-101", hasil[1].id)

            val satu = db.laporanQueries.byId("LAP-101").executeAsOneOrNull()
            assertNotNull(satu)
            assertEquals("AC Ruang E101 Mati", satu.judul)
        } finally {
            driver.close()
        }
    }

    @Test
    fun driverBerkasDesktopMempertahankanDataDanDraf() {
        val dbFile = File("build/tmp/p7-test-persist.db")
        dbFile.parentFile?.mkdirs()
        if (dbFile.exists()) dbFile.delete()

        try {
            // Sesi 1: simpan laporan & draf otomatis lalu tutup driver
            val driver1 = DriverFactory(dbFile.absolutePath).createDriver()
            try {
                val db1 = LaporDatabase(driver1)
                val sumber1 = SumberLaporanOffline(db1)
                sumber1.simpanLokal(
                    Laporan(
                        id = "LAP-201",
                        judul = "Kran Air Rusak",
                        lokasi = "Toilet Gedung C",
                        deskripsi = "Air terus mengalir",
                        status = StatusLaporan.Diproses,
                        waktu = "10:00",
                        timestamp = 5_000L,
                    ),
                )
                val vm1 = FormLaporanViewModel(sumberOffline = sumber1)
                vm1.ubahJudul("Lampu Taman Padam")
                vm1.ubahLokasi("Gerbang Utama")
                vm1.ubahDeskripsi("Dua tiang lampu taman mati saat malam")
            } finally {
                driver1.close()
            }

            // Sesi 2 (simulasi buka ulang aplikasi): driver baru baca berkas .db yang sama
            val driver2 = DriverFactory(dbFile.absolutePath).createDriver()
            try {
                val db2 = LaporDatabase(driver2)
                val sumber2 = SumberLaporanOffline(db2)

                val daftarBertahan = sumber2.ambilSemuaSekali()
                assertEquals(1, daftarBertahan.size)
                assertEquals("LAP-201", daftarBertahan.first().id)
                assertEquals(StatusLaporan.Diproses, daftarBertahan.first().status)

                val vm2 = FormLaporanViewModel(sumberOffline = sumber2)
                assertEquals("Lampu Taman Padam", vm2.uiState.value.judul)
                assertEquals("Gerbang Utama", vm2.uiState.value.lokasi)
                assertEquals("Dua tiang lampu taman mati saat malam", vm2.uiState.value.deskripsi)

                vm2.kirim()
                assertNull(sumber2.ambilDraf())
            } finally {
                driver2.close()
            }
        } finally {
            if (dbFile.exists()) dbFile.delete()
        }
    }

    @Test
    fun segarkanOfflineTetapMenjagaDataLokal() {
        runBlocking {
            val driver = DriverFactory(JdbcSqliteDriver.IN_MEMORY).createDriver()
            val client = buatClient()
            try {
                val db = LaporDatabase(driver)
                val sumberOffline = SumberLaporanOffline(
                    database = db,
                    api = LaporanApi(client = client, baseUrl = "http://127.0.0.1:1"),
                )
                sumberOffline.simpanLokal(
                    Laporan(
                        id = "LAP-301",
                        judul = "Pintu Kelas Macet",
                        lokasi = "Gedung D",
                        deskripsi = "Engsel pintu berkarat",
                        status = StatusLaporan.Menunggu,
                        waktu = "11:00",
                        timestamp = 9_000L,
                    ),
                )

                val hasilSegarkan = sumberOffline.segarkan()
                assertTrue(hasilSegarkan.isFailure)

                val tetapAda = sumberOffline.pantauSemua().first()
                assertEquals(1, tetapAda.size)
                assertEquals("LAP-301", tetapAda.first().id)
            } finally {
                client.close()
                driver.close()
            }
        }
    }
}
