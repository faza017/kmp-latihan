package com.example.laporkampus

import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.navigasi.RuteDetail
import com.example.laporkampus.ui.DetailUiState
import com.example.laporkampus.ui.DetailViewModel
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs

class Pertemuan5Test {

    @Test
    fun ruteDetailDapatDiserialisasi() {
        val asal = RuteDetail(id = "LAP-007")
        val json = Json.encodeToString(asal)
        val hasil = Json.decodeFromString<RuteDetail>(json)
        assertEquals(asal, hasil)
    }

    @Test
    fun detailViewModelMenanganiAdaUbahStatusDanTidakDitemukan() {
        runBlocking {
            PenyimpananLaporan.resetUntukUji()
            val testScope = CoroutineScope(coroutineContext + SupervisorJob())
            try {
                val vmAda = DetailViewModel(
                    id = "LAP-007",
                    penyimpanan = PenyimpananLaporan,
                    scope = testScope,
                )
                yield()

                val stateAwal = vmAda.uiState.value
                assertIs<DetailUiState.Ada>(stateAwal)
                assertEquals("LAP-007", stateAwal.laporan.id)

                PenyimpananLaporan.ubahStatus("LAP-007", StatusLaporan.Selesai("Selesai diperbaiki"))
                yield()

                val stateBaru = vmAda.uiState.value
                assertIs<DetailUiState.Ada>(stateBaru)
                assertIs<StatusLaporan.Selesai>(stateBaru.laporan.status)

                val vmHilang = DetailViewModel(
                    id = "LAP-9999",
                    penyimpanan = PenyimpananLaporan,
                    scope = testScope,
                )
                yield()
                assertIs<DetailUiState.TidakDitemukan>(vmHilang.uiState.value)
            } finally {
                testScope.cancel()
            }
        }
    }

    @Test
    fun formViewModelTandaiSelesaiDiprosesMeresetFlag() {
        PenyimpananLaporan.resetUntukUji()
        val vm = FormLaporanViewModel(PenyimpananLaporan)
        vm.ubahJudul("Kipas Kelas Mati")
        vm.ubahLokasi("Gedung F")
        vm.ubahDeskripsi("Kipas di bagian belakang tidak berputar")
        vm.kirim()

        assertEquals(true, vm.uiState.value.berhasilDikirim)
        vm.tandaiSelesaiDiproses()
        assertFalse(vm.uiState.value.berhasilDikirim)
    }
}
