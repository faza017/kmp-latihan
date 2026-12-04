package com.example.laporkampus.ui

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.laporkampus.platform.vibrate

private tailrec fun Context.cariActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.cariActivity()
    else -> null
}

@Composable
actual fun TombolFoto(
    onFotoDiambil: (String) -> Unit,
    modifier: Modifier,
) {
    val context = LocalContext.current
    val activity = remember(context) { context.cariActivity() }
    var jumlahPenolakan by remember { mutableIntStateOf(0) }
    var statusPesan by remember { mutableStateOf<String?>(null) }

    val kameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview(),
    ) { bitmap ->
        if (bitmap != null) {
            vibrate()
            statusPesan = "Foto bukti berhasil diambil (${bitmap.width}x${bitmap.height})"
            onFotoDiambil("foto_kamera_${bitmap.width}x${bitmap.height}.jpg")
        } else {
            statusPesan = "Pengambilan foto dibatalkan."
        }
    }

    val izinLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { diizinkan ->
        if (diizinkan) {
            jumlahPenolakan = 0
            statusPesan = "Izin kamera diberikan."
            kameraLauncher.launch(null)
        } else {
            jumlahPenolakan += 1
            val bisaMintaLagi = activity?.let {
                ActivityCompat.shouldShowRequestPermissionRationale(it, Manifest.permission.CAMERA)
            } ?: false
            statusPesan = if (bisaMintaLagi || jumlahPenolakan == 1) {
                "Izin kamera diperlukan untuk mengambil foto bukti kerusakan."
            } else {
                "Izin kamera ditolak permanen. Buka Pengaturan aplikasi untuk mengaktifkannya."
            }
        }
    }

    val sudahDiizinkan = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.CAMERA,
    ) == PackageManager.PERMISSION_GRANTED

    val perluBukaPengaturan = !sudahDiizinkan && jumlahPenolakan >= 2 && (
        activity?.let {
            !ActivityCompat.shouldShowRequestPermissionRationale(it, Manifest.permission.CAMERA)
        } ?: true
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        OutlinedButton(
            onClick = {
                if (sudahDiizinkan) {
                    kameraLauncher.launch(null)
                } else {
                    izinLauncher.launch(Manifest.permission.CAMERA)
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (sudahDiizinkan) "Ambil Foto Bukti (Kamera)" else "Izinkan & Ambil Foto Bukti")
        }

        statusPesan?.let { pesan ->
            Text(
                text = pesan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        if (perluBukaPengaturan) {
            TextButton(
                onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null),
                    )
                    context.startActivity(intent)
                },
            ) {
                Text("Buka Pengaturan")
            }
        }
    }
}
