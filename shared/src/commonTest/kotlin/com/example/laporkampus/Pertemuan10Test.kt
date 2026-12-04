package com.example.laporkampus

import com.example.laporkampus.ai.AsistenGagal
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberLaporanPalsuUji
import com.example.laporkampus.data.SumberPemesananUji
import com.example.laporkampus.model.PemesananLapangan
import com.example.laporkampus.ui.AsistenUiState
import com.example.laporkampus.ui.AsistenViewModel
import com.example.laporkampus.ui.FormLaporanUiState
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class Pertemuan10Test {

    // --- 4 test bisaKirim dengan pola Arrange, Act, Assert ---

    @Test
    fun bisaKirim_semuaKosong_mengembalikanFalse() {
        // Arrange
        val state = FormLaporanUiState()
        // Act
        val hasil = state.bisaKirim
        // Assert
        assertFalse(hasil)
    }

    @Test
    fun bisaKirim_judulKurangDariTigaHuruf_mengembalikanFalse() {
        // Arrange
        val state = FormLaporanUiState(judul = "AC", lokasi = "Gedung E", deskripsi = "Mati")
        // Act
        val hasil = state.bisaKirim
        // Assert
        assertFalse(hasil)
    }

    @Test
    fun bisaKirim_lokasiHanyaSpasi_mengembalikanFalse() {
        // Arrange
        val state = FormLaporanUiState(judul = "Lampu Mati", lokasi = "   ", deskripsi = "Di ruang E201")
        // Act
        val hasil = state.bisaKirim
        // Assert
        assertFalse(hasil)
    }

    @Test
    fun bisaKirim_semuaTerisiBenar_mengembalikanTrue() {
        // Arrange
        val state = FormLaporanUiState(judul = "Lampu Mati", lokasi = "Gedung E", deskripsi = "Tidak menyala")
        // Act
        val hasil = state.bisaKirim
        // Assert
        assertTrue(hasil)
    }

    // --- Fake tema kelompok dengan gagal yang bisa diatur ---

    @Test
    fun sumberPemesananUji_dapatMengaturModeBerhasilDanGagal() {
        runBlocking {
            val sumber = SumberPemesananUji()
            assertTrue(sumber.ambilSemua().isSuccess)

            sumber.gagal = true
            val gagalAmbil = sumber.ambilSemua()
            assertTrue(gagalAmbil.isFailure)

            val gagalSimpan = sumber.simpan(
                PemesananLapangan(
                    id = "ORD-002",
                    namaPemesan = "Faza",
                    namaLapangan = "Futsal B",
                    tanggal = "2026-12-07",
                    jamMulai = "20:00",
                    durasiJam = 1,
                    totalHarga = 100_000,
                ),
            )
            assertTrue(gagalSimpan.isFailure)
        }
    }

    // --- 2 test FormLaporanViewModel: berhasil dan gagal ---

    @Test
    fun formViewModel_kirimBerhasil_mengesetPesanSukses() {
        runBlocking {
            PenyimpananLaporan.resetUntukUji()
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            try {
                val fake = SumberLaporanPalsuUji(gagal = false)
                val vm = FormLaporanViewModel(PenyimpananLaporan, fake, scope = testScope)
                vm.ubahJudul("Proyektor Rusak")
                vm.ubahLokasi("GKU 1")
                vm.ubahDeskripsi("Proyektor ruang 102 mati total")

                vm.kirim()
                for (i in 0 until 20) {
                    if (vm.uiState.value.pesanSukses != null) break
                    delay(10L)
                }

                assertEquals("Laporan terkirim", vm.uiState.value.pesanSukses)
                assertEquals(1, fake.terkirim.size)
            } finally {
                testScope.cancel()
            }
        }
    }

    @Test
    fun formViewModel_kirimGagal_menampilkanPesanGalat() {
        runBlocking {
            PenyimpananLaporan.resetUntukUji()
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            try {
                val fake = SumberLaporanPalsuUji(gagal = true, pesanGagal = "Server sibuk")
                val vm = FormLaporanViewModel(PenyimpananLaporan, fake, scope = testScope)
                vm.ubahJudul("AC Bocor")
                vm.ubahLokasi("Gedung E")
                vm.ubahDeskripsi("Air menetes ke meja")

                vm.kirim()
                for (i in 0 until 20) {
                    if (vm.uiState.value.pesanGalat != null) break
                    delay(10L)
                }

                assertEquals("Server sibuk", vm.uiState.value.pesanGalat)
                assertEquals(0, fake.terkirim.size)
            } finally {
                testScope.cancel()
            }
        }
    }

    // --- 3 test AsistenViewModel: Awal, Berhasil, Gagal ---

    @Test
    fun asistenViewModel_keadaanAwal_adalahAwal() {
        val vm = AsistenViewModel(AsistenPalsu(jedaMs = 1L))
        assertIs<AsistenUiState.Awal>(vm.uiState.value)
    }

    @Test
    fun asistenViewModel_asistenBerhasil_menampilkanSaran() {
        runBlocking {
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            try {
                val vm = AsistenViewModel(AsistenPalsu(jedaMs = 1L), scope = testScope)
                vm.ubahDeskripsi("Lampu kelas mati")
                vm.mintaSaran()
                for (i in 0 until 30) {
                    if (vm.uiState.value is AsistenUiState.Berhasil) break
                    delay(10L)
                }
                val state = vm.uiState.value
                assertIs<AsistenUiState.Berhasil>(state)
                assertEquals("Listrik", state.saran.kategori)
            } finally {
                testScope.cancel()
            }
        }
    }

    @Test
    fun asistenViewModel_asistenGagal_menampilkanGagal() {
        runBlocking {
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            try {
                val vm = AsistenViewModel(AsistenGagal("Timeout AI"), scope = testScope)
                vm.ubahDeskripsi("Kran air bocor")
                vm.mintaSaran()
                for (i in 0 until 20) {
                    if (vm.uiState.value is AsistenUiState.Gagal) break
                    delay(10L)
                }
                val state = vm.uiState.value
                assertIs<AsistenUiState.Gagal>(state)
                assertEquals("Timeout AI", state.pesan)
            } finally {
                testScope.cancel()
            }
        }
    }
}
