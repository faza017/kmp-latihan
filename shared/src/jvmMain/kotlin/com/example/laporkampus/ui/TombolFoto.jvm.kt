package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laporkampus.platform.vibrate

@Composable
actual fun TombolFoto(
    onFotoDiambil: (String) -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        OutlinedButton(
            onClick = {
                vibrate()
                onFotoDiambil("foto_desktop_bukti.jpg")
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Lampirkan Foto Bukti (Fallback Desktop)")
        }
        Text(
            text = "Di Desktop menggunakan fallback file contoh karena kamera mobile tidak tersedia.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
