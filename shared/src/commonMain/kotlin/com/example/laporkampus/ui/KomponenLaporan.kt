package com.example.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.model.adaFoto
import com.example.laporkampus.model.label

@Composable
fun BarisLokasi(
    lokasi: String,
    waktu: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = waktu,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.End,
        )
    }
}

@Composable
fun LabelStatus(
    status: StatusLaporan,
    modifier: Modifier = Modifier,
) {
    val (warnaLatar, warnaTeks) = when (status) {
        StatusLaporan.Menunggu -> Color(0xFFE0E0E0) to Color(0xFF424242)
        StatusLaporan.Diproses -> Color(0xFFFFF3CD) to Color(0xFF856404)
        is StatusLaporan.Selesai -> Color(0xFFD4EDDA) to Color(0xFF155724)
        is StatusLaporan.Ditolak -> Color(0xFFF8D7DA) to Color(0xFF721C24)
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = warnaLatar,
    ) {
        Text(
            text = status.label(),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = warnaTeks,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun FotoLaporan(
    laporan: Laporan,
    labelDiAtas: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE3ECF8)),
    ) {
        if (!labelDiAtas) {
            LabelStatus(
                status = laporan.status,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp),
            )
        }

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    if (laporan.adaFoto()) Color(0xFFD2E3FC) else Color(0xFFECEFF1),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = if (laporan.adaFoto()) "Lampiran Foto: ${laporan.id}" else "Tanpa Lampiran Foto",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF37474F),
            )
        }

        if (labelDiAtas) {
            LabelStatus(
                status = laporan.status,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp),
            )
        }
    }
}

@Composable
fun KotakUrutanPadding(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(Color(0xFFBBDEFB), RoundedCornerShape(8.dp))
                .padding(8.dp),
        ) {
            Text(
                text = "Urutan Modifier: padding(16.dp) luar -> background biru -> padding(8.dp) dalam",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF0D47A1),
            )
        }
    }
}

@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: (Laporan) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onKlik(laporan) },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!ringkas) {
                FotoLaporan(laporan = laporan, labelDiAtas = true)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "[${laporan.id}] ${laporan.judul}",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (ringkas) {
                    Spacer(modifier = Modifier.padding(start = 8.dp))
                    LabelStatus(status = laporan.status)
                }
            }
            BarisLokasi(lokasi = laporan.lokasi, waktu = laporan.waktu)
            if (!ringkas) {
                Text(
                    text = laporan.deskripsi,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
