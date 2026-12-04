package com.example.laporkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.model.StatusLaporan

@Composable
fun LayarPeta(
    onBukaDetail: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    var hanyaAktif by rememberSaveable { mutableStateOf(true) }

    val perLokasi = daftar
        .filter { !hanyaAktif || it.status !is StatusLaporan.Selesai }
        .groupBy { it.lokasi }
        .entries
        .toList()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Peta Lokasi Laporan",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        FilterChip(
            selected = hanyaAktif,
            onClick = { hanyaAktif = !hanyaAktif },
            label = { Text(if (hanyaAktif) "Hanya Belum Selesai" else "Semua Laporan") },
        )
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(perLokasi, key = { it.key }) { (lokasi, itemLokasi) ->
                val contohPertama = itemLokasi.first()
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onBukaDetail(contohPertama.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = lokasi, fontWeight = FontWeight.SemiBold)
                            Text(
                                text = "Klik untuk buka ${contohPertama.id}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Text(
                            text = "${itemLokasi.size} laporan",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LayarProfil(modifier: Modifier = Modifier) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    val jumlahMenunggu = daftar.count { it.status is StatusLaporan.Menunggu }
    val jumlahDiproses = daftar.count { it.status is StatusLaporan.Diproses }
    val jumlahSelesai = daftar.count { it.status is StatusLaporan.Selesai }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Profil Pelapor",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        SapaanPelapor()
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text("Ringkasan Laporan", fontWeight = FontWeight.SemiBold)
                Text("Total laporan: ${daftar.size}")
                Text("Menunggu: $jumlahMenunggu | Diproses: $jumlahDiproses | Selesai: $jumlahSelesai")
            }
        }
    }
}
