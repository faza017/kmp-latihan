package com.example.laporkampus

import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.jaringan.LaporanApi
import com.example.laporkampus.jaringan.LaporanDto
import com.example.laporkampus.jaringan.PemesananDto
import com.example.laporkampus.jaringan.artiStatus
import com.example.laporkampus.jaringan.buatClient
import com.example.laporkampus.jaringan.keLaporan
import com.example.laporkampus.jaringan.pesanUntuk
import com.example.laporkampus.ui.DaftarUiState
import com.example.laporkampus.ui.DaftarViewModel
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class Pertemuan6Test {

    @Test
    fun artiStatusMenangani3xxDanLainnya() {
        assertEquals("Berhasil (200)", artiStatus(200))
        assertEquals("Dialihkan (301 - Redirect)", artiStatus(301))
        assertEquals("Permintaan gagal di sisi klien (404)", artiStatus(404))
        assertEquals("Server sedang bermasalah (500)", artiStatus(500))
    }

    @Test
    fun ignoreUnknownKeysFalseMelemparErrorSaatAdaFieldAsing() {
        val jsonKetat = Json { ignoreUnknownKeys = false }
        val payloadDenganFieldAsing = """{"id":1,"userId":1,"title":"Uji","body":"Isi","extra_field":"asing"}"""
        val error = assertFailsWith<SerializationException> {
            jsonKetat.decodeFromString<LaporanDto>(payloadDenganFieldAsing)
        }
        println("UNKNOWN_KEY_ERROR=${error.message}")
        assertTrue(error.message?.contains("extra_field") == true)
    }

    @Test
    fun dtoKonversiKeLaporanDanPemesananDtoSerialisasi() {
        val dto = LaporanDto(id = 7, userId = 2, title = "lampu mati", body = "di ruang kelas")
        val laporan = dto.keLaporan()
        assertEquals("LAP-007", laporan.id)
        assertEquals("Lampu mati", laporan.judul)
        assertEquals("Gedung Kampus #2", laporan.lokasi)

        val pemesanan = PemesananDto(
            id = 19,
            namaPemesan = "M Faza Prasetyo",
            namaLapangan = "Lapangan Futsal A",
            tanggal = "2026-12-05",
            jamMulai = "19:00",
            durasiJam = 2,
            totalHarga = 200_000,
            status = "Dikonfirmasi",
            catatanTambahan = null,
        )
        val encoded = Json.encodeToString(pemesanan)
        assertTrue(encoded.contains("nama_pemesan"))
        val decoded = Json.decodeFromString<PemesananDto>(encoded)
        assertEquals(pemesanan, decoded)
    }

    @Test
    fun pesanUntukMemetakanErrorJaringanDanSerialisasi() {
        assertEquals(
            "Format data dari server tidak sesuai.",
            pesanUntuk(SerializationException("unexpected")),
        )
        assertEquals(
            "Gagal terhubung ke server. Periksa koneksi internet Anda.",
            pesanUntuk(IOException("offline")),
        )
    }

    @Test
    fun sumberJaringanDanViewModelKeadaanBerhasilSertaGagal() {
        runBlocking {
            PenyimpananLaporan.resetUntukUji()
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            val client = buatClient()
            try {
                val sumberAsli = SumberLaporanJaringan(
                    api = LaporanApi(client = client),
                    penyimpanan = PenyimpananLaporan,
                )
                val hasilMuat = sumberAsli.muatSemua()
                assertTrue(hasilMuat.isSuccess, "Gagal muat dari JSONPlaceholder: ${hasilMuat.exceptionOrNull()}")
                assertEquals(20, hasilMuat.getOrThrow().size)

                val formVm = FormLaporanViewModel(
                    penyimpanan = PenyimpananLaporan,
                    sumberJaringan = sumberAsli,
                    scope = testScope,
                )
                formVm.ubahJudul("Proyektor Rusak")
                formVm.ubahLokasi("Gedung E")
                formVm.ubahDeskripsi("Tidak mau menyala")
                formVm.kirim()
                for (i in 0 until 100) {
                    if (formVm.uiState.value.pesanSukses != null || formVm.uiState.value.pesanGalat != null) break
                    delay(100L)
                }
                assertEquals("Laporan terkirim", formVm.uiState.value.pesanSukses)

                val sumberOffline = SumberLaporanJaringan(
                    api = LaporanApi(client = client, baseUrl = "http://127.0.0.1:1"),
                    penyimpanan = PenyimpananLaporan,
                )
                val daftarVmGagal = DaftarViewModel(
                    sumber = sumberOffline,
                    penyimpanan = PenyimpananLaporan,
                    scope = testScope,
                    muatOtomatis = true,
                )
                for (i in 0 until 50) {
                    if (daftarVmGagal.uiState.value is DaftarUiState.Gagal) break
                    delay(100L)
                }
                val stateGagal = daftarVmGagal.uiState.value
                assertIs<DaftarUiState.Gagal>(stateGagal)
                assertTrue(stateGagal.pesan.isNotBlank())
            } finally {
                client.close()
                testScope.cancel()
            }
        }
    }
}
