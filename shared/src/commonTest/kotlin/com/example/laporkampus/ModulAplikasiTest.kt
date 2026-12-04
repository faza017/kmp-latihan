package com.example.laporkampus

import com.example.laporkampus.ai.AsistenLaporan
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.data.SumberKirimLaporan
import com.example.laporkampus.data.SumberLaporanPalsuUji
import com.example.laporkampus.di.uiModule
import com.example.laporkampus.ui.AsistenViewModel
import com.example.laporkampus.ui.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertNotNull

class ModulAplikasiTest : KoinTest {

    private val modulUji = module {
        single<SumberKirimLaporan> { SumberLaporanPalsuUji() }
        single<AsistenLaporan> { AsistenPalsu(jedaMs = 1L) }
    }

    @BeforeTest
    fun siapkanKoin() {
        stopKoin()
        startKoin {
            modules(modulUji, uiModule)
        }
    }

    @AfterTest
    fun bersihkanKoin() {
        stopKoin()
    }

    @Test
    fun koinMenyediakanDependensiDanViewModelUji() {
        val sumber: SumberKirimLaporan = get()
        val asisten: AsistenLaporan = get()
        val formVm: FormLaporanViewModel = get()
        val asistenVm: AsistenViewModel = get()

        assertIs<SumberLaporanPalsuUji>(sumber)
        assertIs<AsistenPalsu>(asisten)
        assertNotNull(formVm)
        assertNotNull(asistenVm)
    }
}
