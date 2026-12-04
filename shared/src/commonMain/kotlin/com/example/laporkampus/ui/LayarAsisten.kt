package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.ai.SaranLaporan

@Composable
fun KartuSaran(
    saran: SaranLaporan,
    onGunakan: () -> Unit,
    onAbaikan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val warnaUrgensi = when (saran.urgensi.lowercase()) {
        "tinggi" -> Color(0xFFF8D7DA) to Color(0xFF721C24)
        "sedang" -> Color(0xFFFFF3CD) to Color(0xFF856404)
        else -> Color(0xFFD4EDDA) to Color(0xFF155724)
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "Saran Asisten (Anda tetap penentu akhir)",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold,
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Text(
                        text = "Kategori: ${saran.kategori}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = warnaUrgensi.first,
                ) {
                    Text(
                        text = "Urgensi: ${saran.urgensi}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = warnaUrgensi.second,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Text(
                text = saran.ringkasan,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = saran.alasan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onGunakan,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Gunakan Saran")
                }
                OutlinedButton(onClick = onAbaikan) {
                    Text("Abaikan")
                }
            }
        }
    }
}

@Composable
fun LayarAsisten(
    onGunakanSaran: (SaranLaporan) -> Unit = {},
    // Ganti satu baris AsistenPalsu() -> AsistenGemini(apiKey) jika memakai kunci live
    viewModel: AsistenViewModel = viewModel { AsistenViewModel(AsistenPalsu()) },
    modifier: Modifier = Modifier,
) {
    val deskripsi by viewModel.deskripsi.collectAsState()
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Asisten Saran Laporan",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )

        KolomTeks(
            label = "Ceritakan kondisi fasilitas",
            nilai = deskripsi,
            onUbah = viewModel::ubahDeskripsi,
            banyakBaris = true,
        )

        Button(
            onClick = viewModel::mintaSaran,
            enabled = state !is AsistenUiState.Memuat,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (state is AsistenUiState.Memuat) "Menganalisis..." else "Minta Saran AI")
        }

        when (val s = state) {
            AsistenUiState.Awal -> {
                Text(
                    text = "Masukkan keluhan fasilitas kampus, lalu tekan Minta Saran AI untuk melihat rekomendasi kategori dan urgensi.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            AsistenUiState.Memuat -> {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CircularProgressIndicator()
                        Text("Meminta saran dari asisten...")
                    }
                }
            }

            is AsistenUiState.Berhasil -> {
                KartuSaran(
                    saran = s.saran,
                    onGunakan = { onGunakanSaran(s.saran) },
                    onAbaikan = viewModel::reset,
                )
            }

            is AsistenUiState.Gagal -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "Gagal: ${s.pesan}",
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            fontWeight = FontWeight.Medium,
                        )
                        OutlinedButton(onClick = viewModel::mintaSaran) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        }
    }
}
