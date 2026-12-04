package com.example.laporkampus

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberLaporanPalsuUji
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.FormLaporanViewModel
import kotlin.test.Test

class FormLaporanUiTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun formMengaktifkanTombolKirimSaatTerisiDanMeresetSaatKosongkan() = runComposeUiTest {
        PenyimpananLaporan.resetUntukUji()
        val vm = FormLaporanViewModel(
            penyimpanan = PenyimpananLaporan,
            sumberJaringan = SumberLaporanPalsuUji(),
        )

        setContent {
            FormLaporanScreen(
                viewModel = vm,
                onKembali = {},
            )
        }

        onNodeWithText("Kirim Laporan").assertIsNotEnabled()

        onNodeWithText("Judul Laporan").performTextInput("Lampu Kelas Mati")
        onNodeWithText("Lokasi Kejadian").performTextInput("Gedung E Lt. 2")
        onNodeWithText("Deskripsi Masalah").performTextInput("Lampu depan kelas padam")

        onNodeWithText("Kirim Laporan").performScrollTo().assertIsEnabled()

        onNodeWithText("Kosongkan").performScrollTo().performClick()
        onNodeWithText("Kirim Laporan").performScrollTo().assertIsNotEnabled()
    }
}
