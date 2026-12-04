package com.example.laporkampus.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Komponen input teks stateless (tanpa `remember` internal).
 * Nilai turun lewat `nilai` dan perubahan naik lewat `onUbah`.
 */
@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onUbah: (String) -> Unit,
    galat: String? = null,
    banyakBaris: Boolean = false,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        singleLine = !banyakBaris,
        minLines = if (banyakBaris) 3 else 1,
        maxLines = if (banyakBaris) 5 else 1,
        isError = galat != null,
        supportingText = galat?.let { pesan ->
            {
                Text(
                    text = pesan,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        },
    )
}
