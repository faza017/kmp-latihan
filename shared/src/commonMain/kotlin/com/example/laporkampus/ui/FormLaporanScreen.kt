package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laporkampus.data.SumberLaporanJaringan

@Composable
fun FormLaporanScreen(
    viewModel: FormLaporanViewModel = viewModel {
        FormLaporanViewModel(sumberJaringan = SumberLaporanJaringan())
    },
    onKembali: () -> Unit,
    onSelesai: () -> Unit = onKembali,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsState()
    var namaFoto by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(state.pesanSukses) {
        if (state.pesanSukses == "Laporan terkirim") {
            viewModel.tandaiSelesaiDiproses()
            onSelesai()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Buat Laporan Baru",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            TextButton(onClick = onKembali) {
                Text("Kembali")
            }
        }

        KolomTeks(
            label = "Judul Laporan",
            nilai = state.judul,
            onUbah = viewModel::ubahJudul,
            galat = state.galatJudul,
        )

        KolomTeks(
            label = "Lokasi Kejadian",
            nilai = state.lokasi,
            onUbah = viewModel::ubahLokasi,
        )

        KolomTeks(
            label = "Deskripsi Masalah",
            nilai = state.deskripsi,
            onUbah = viewModel::ubahDeskripsi,
            banyakBaris = true,
        )

        TombolFoto(onFotoDiambil = { namaFoto = it })
        namaFoto?.let { foto ->
            Text(
                text = "Foto terlampir: $foto",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
            )
        }

        state.pesanGalat?.let { galat ->
            Text(
                text = galat,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(
                onClick = { viewModel.kirim() },
                enabled = state.bisaKirim,
                modifier = Modifier.weight(1f),
            ) {
                Text(if (state.sedangMengirim) "Mengirim..." else "Kirim Laporan")
            }
            OutlinedButton(
                onClick = {
                    namaFoto = null
                    viewModel.kosongkan()
                },
                enabled = !state.sedangMengirim,
            ) {
                Text("Kosongkan")
            }
        }
    }
}
