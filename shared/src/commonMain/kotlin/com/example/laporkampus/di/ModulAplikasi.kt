package com.example.laporkampus.di

import com.example.laporkampus.ai.AsistenLaporan
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.data.SumberKirimLaporan
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.jaringan.LaporanApi
import com.example.laporkampus.jaringan.buatClient
import com.example.laporkampus.ui.AsistenViewModel
import com.example.laporkampus.ui.DaftarViewModel
import com.example.laporkampus.ui.DetailViewModel
import com.example.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(client = get()) }
    single { SumberLaporanJaringan(api = get(), penyimpanan = PenyimpananLaporan) }
    single<SumberKirimLaporan> { get<SumberLaporanJaringan>() }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { DaftarViewModel(sumber = get(), penyimpanan = PenyimpananLaporan) }
    viewModel {
        FormLaporanViewModel(
            penyimpanan = PenyimpananLaporan,
            sumberJaringan = get<SumberKirimLaporan>(),
        )
    }
    viewModel { (id: String) ->
        DetailViewModel(id = id, penyimpanan = PenyimpananLaporan)
    }
    viewModel { AsistenViewModel(asisten = get()) }
}

val modulAplikasi = listOf(dataModule, uiModule)
