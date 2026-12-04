package com.example.laporkampus

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.LayarUtama

@Composable
fun App() {
    MaterialTheme {
        var bukaForm by rememberSaveable { mutableStateOf(false) }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            if (bukaForm) {
                FormLaporanScreen(
                    onKembali = { bukaForm = false },
                )
            } else {
                LayarUtama(
                    onTambahLaporan = { bukaForm = true },
                )
            }
        }
    }
}
