package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.laporanBelumSelesaiTerbaru

enum class ModeSusunan {
    SpacedBy,
    SpaceBetween,
    Center,
}

@Composable
fun LayarDaftar(
    daftar: List<Laporan>,
    mode: ModeSusunan = ModeSusunan.SpacedBy,
    modifier: Modifier = Modifier,
) {
    val arrangement = when (mode) {
        ModeSusunan.SpacedBy -> Arrangement.spacedBy(12.dp)
        ModeSusunan.SpaceBetween -> Arrangement.SpaceBetween
        ModeSusunan.Center -> Arrangement.Center
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = arrangement,
    ) {
        daftar.take(3).forEach { laporan ->
            KartuLaporan(laporan = laporan, ringkas = true)
        }
    }
}

@Composable
fun DaftarDenganColumnForEach(
    daftar: List<Laporan>,
    onKlik: (Laporan) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        daftar.forEach { laporan ->
            KartuLaporan(laporan = laporan, ringkas = true, onKlik = onKlik)
        }
    }
}

@Composable
fun LayarUtama(
    onTambahLaporan: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val semuaLaporan by PenyimpananLaporan.daftar.collectAsState()
    var hanyaBelumSelesai by remember { mutableStateOf(true) }
    var modeRingkas by remember { mutableStateOf(false) }
    var laporanDipilih by remember { mutableStateOf<Laporan?>(null) }

    val daftarTampil = remember(semuaLaporan, hanyaBelumSelesai) {
        if (hanyaBelumSelesai) {
            semuaLaporan.laporanBelumSelesaiTerbaru()
        } else {
            semuaLaporan.sortedByDescending { it.timestamp }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onTambahLaporan) {
                Text("+ Buat Laporan")
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SapaanPelapor()

            TombolAksi(
                labelUtama = if (hanyaBelumSelesai) "Belum Selesai (${daftarTampil.size})" else "Semua (${daftarTampil.size})",
                labelSekunder = if (modeRingkas) "Mode Lengkap" else "Mode Ringkas",
                labelTeks = "Reset",
                onUtama = { hanyaBelumSelesai = !hanyaBelumSelesai },
                onSekunder = { modeRingkas = !modeRingkas },
                onTeks = {
                    hanyaBelumSelesai = true
                    modeRingkas = false
                    laporanDipilih = null
                },
            )

            KotakUrutanPadding()

            Text(
                text = laporanDipilih?.let { "Dipilih: [${it.id}] ${it.judul}" }
                    ?: "Daftar Laporan (${daftarTampil.size} item, terbaru di atas)",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary,
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(
                    items = daftarTampil,
                    key = { it.id },
                ) { item ->
                    when {
                        modeRingkas -> KartuLaporan(laporan = item, ringkas = true, onKlik = { laporanDipilih = it })
                        item.id.endsWith("2") -> KartuLaporan(laporan = item)
                        else -> KartuLaporan(laporan = item, ringkas = false, onKlik = { laporanDipilih = it })
                    }
                }
            }
        }
    }
}
