package com.example.laporkampus

import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.ui.FormLaporanUiState
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class Pertemuan4Test {

    @Test
    fun uiStateMenghitungGalatJudulDanBisaKirim() {
        val kosong = FormLaporanUiState()
        assertNull(kosong.galatJudul)
        assertFalse(kosong.bisaKirim)

        val duaHuruf = FormLaporanUiState(judul = "AC", lokasi = "Gedung E", deskripsi = "Mati")
        assertEquals("Judul minimal 3 huruf", duaHuruf.galatJudul)
        assertFalse(duaHuruf.bisaKirim)

        val lengkap = FormLaporanUiState(judul = "AC Rusak", lokasi = "Gedung E", deskripsi = "Tidak dingin")
        assertNull(lengkap.galatJudul)
        assertTrue(lengkap.bisaKirim)
    }

    @Test
    fun viewModelMengubahKosongkanDanMenyimpanKePenyimpanan() {
        PenyimpananLaporan.resetUntukUji()
        val awalCount = PenyimpananLaporan.daftar.value.size
        val vm = FormLaporanViewModel(PenyimpananLaporan)

        vm.ubahJudul("AC")
        vm.ubahLokasi("Gedung E Lt. 2")
        vm.ubahDeskripsi("AC ruang kuliah mati")
        assertEquals("Judul minimal 3 huruf", vm.uiState.value.galatJudul)
        assertFalse(vm.uiState.value.bisaKirim)

        var dipanggil = false
        vm.kirim { dipanggil = true }
        assertFalse(dipanggil)
        assertEquals("Judul minimal 3 huruf", vm.uiState.value.pesanGalat)
        assertEquals(awalCount, PenyimpananLaporan.daftar.value.size)

        vm.ubahJudul("AC Ruang Kuliah Mati")
        assertTrue(vm.uiState.value.bisaKirim)

        vm.kosongkan()
        assertEquals("", vm.uiState.value.judul)
        assertEquals("", vm.uiState.value.lokasi)
        assertEquals("", vm.uiState.value.deskripsi)

        vm.ubahJudul("Proyektor Mati")
        vm.ubahLokasi("Ruang E201")
        vm.ubahDeskripsi("Lampu proyektor tidak menyala sejak pagi")
        vm.kirim { dipanggil = true }

        assertTrue(dipanggil)
        assertEquals(awalCount + 1, PenyimpananLaporan.daftar.value.size)
        val teratas = PenyimpananLaporan.daftar.value.first()
        assertEquals("Proyektor Mati", teratas.judul)
        assertEquals("Ruang E201", teratas.lokasi)
    }

    @Test
    fun stateFlowUrutanNilaiDanDeduplikasi() = runBlocking {
        val state1 = MutableStateFlow("Menunggu")
        val hasilUrutan1 = mutableListOf<String>()
        val job1 = launch(start = CoroutineStart.UNDISPATCHED) {
            state1.collect { hasilUrutan1.add(it) }
        }
        yield()
        state1.value = "Menunggu"
        yield()
        state1.value = "Diproses"
        yield()
        state1.value = "Selesai"
        yield()
        job1.cancel()

        val state2 = MutableStateFlow("Menunggu")
        val hasilUrutan2 = mutableListOf<String>()
        val job2 = launch(start = CoroutineStart.UNDISPATCHED) {
            state2.collect { hasilUrutan2.add(it) }
        }
        yield()
        state2.value = "Diproses"
        yield()
        state2.value = "Menunggu"
        yield()
        state2.value = "Selesai"
        yield()
        job2.cancel()

        println("STATEFLOW_URUTAN_1=$hasilUrutan1")
        println("STATEFLOW_URUTAN_2=$hasilUrutan2")

        assertEquals(listOf("Menunggu", "Diproses", "Selesai"), hasilUrutan1)
        assertEquals(listOf("Menunggu", "Diproses", "Menunggu", "Selesai"), hasilUrutan2)
    }
}
