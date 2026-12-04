package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laporkampus.model.StatusLaporan
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun LayarDetail(
    id: String,
    onKembali: () -> Unit,
    viewModel: DetailViewModel = koinViewModel(
        key = "detail-$id",
        parameters = { parametersOf(id) },
    ),
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Detail Laporan",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            TextButton(onClick = onKembali) {
                Text("Kembali")
            }
        }

        when (val s = state) {
            DetailUiState.Memuat -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CircularProgressIndicator()
                        Text("Memuat laporan $id...")
                    }
                }
            }

            is DetailUiState.TidakDitemukan -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "Laporan dengan ID \"${s.id}\" tidak ditemukan.",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                        Button(onClick = onKembali) {
                            Text("Kembali ke Daftar")
                        }
                    }
                }
            }

            is DetailUiState.Ada -> {
                val laporan = s.laporan
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    FotoLaporan(laporan = laporan, labelDiAtas = true)
                    Text(
                        text = "[${laporan.id}] ${laporan.judul}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    BarisLokasi(lokasi = laporan.lokasi, waktu = laporan.waktu)
                    LabelStatus(status = laporan.status)
                    Text(
                        text = laporan.deskripsi,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.ubahStatus(StatusLaporan.Diproses) },
                            modifier = Modifier.weight(1f),
                        ) {
                            Text("Tandai Diproses")
                        }
                        Button(
                            onClick = {
                                viewModel.ubahStatus(StatusLaporan.Selesai("Selesai ditangani petugas"))
                            },
                            modifier = Modifier.weight(1f),
                        ) {
                            Text("Tandai Selesai")
                        }
                    }
                }
            }
        }
    }
}
