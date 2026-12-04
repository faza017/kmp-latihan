package com.example.laporkampus.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun TombolFoto(
    onFotoDiambil: (String) -> Unit,
    modifier: Modifier = Modifier,
)
