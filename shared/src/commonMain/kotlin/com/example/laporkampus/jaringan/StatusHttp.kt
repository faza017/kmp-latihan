package com.example.laporkampus.jaringan

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil ($kode)"
    in 300..399 -> "Dialihkan ($kode - Redirect)"
    in 400..499 -> "Permintaan gagal di sisi klien ($kode)"
    in 500..599 -> "Server sedang bermasalah ($kode)"
    else -> "Status tidak dikenal ($kode)"
}
