# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 (`expect` / `actual`)
- `Platform.kt`, `Platform.android.kt`, `Platform.jvm.kt`, `Greeting.kt`

### Pertemuan 2 (Model, Null Safety, Coroutines, Flow, OOP)
- `model/Laporan.kt`, `model/PemesananLapangan.kt`, `model/NetworkResult.kt`
- `coroutines/LaporanCoroutines.kt`, `flow/SumberLaporanPalsu.kt`

### Pertemuan 3 (Compose Multiplatform, Layout, Modifier, LazyColumn, Collections)
- `ui/SapaanPelapor.kt`, `ui/KomponenLaporan.kt`, `ui/LayarDaftar.kt`, `util/Pertemuan3Util.kt`, `model/Produk.kt`

### Pertemuan 4 (State, State Hoisting, ViewModel, MVVM, StateFlow)
- `ui/KolomTeks.kt`, `ui/FormLaporanUiState.kt`, `ui/FormLaporanViewModel.kt`, `ui/FormLaporanScreen.kt`, `data/PenyimpananLaporan.kt`

### Pertemuan 5 (Navigation Compose, `@Serializable` Routes, BottomBar, Detail Screen)
- `navigasi/Rute.kt`, `ui/DetailUiState.kt`, `ui/DetailViewModel.kt`, `ui/LayarDetail.kt`, `ui/LayarTabTambahan.kt`, `App.kt`

### Pertemuan 6 (HTTP, REST, DTO, Ktor Client, Repository Jaringan, 4 Keadaan Layar)
- **Alamat API**: `https://jsonplaceholder.typicode.com` (`/posts`, `/posts/{id}`, `POST /posts`)
- **Engine Ktor**: `ktor-client-okhttp` (`androidMain`) dan `ktor-client-cio` (`jvmMain`), plus izin `INTERNET`
- `jaringan/StatusHttp.kt`, `jaringan/PesanError.kt`, `jaringan/LaporanDto.kt`, `jaringan/PemesananDto.kt`, `jaringan/LaporanApi.kt`
- `data/SumberLaporanJaringan.kt`, `ui/DaftarUiState.kt`, `ui/DaftarViewModel.kt`

### Pertemuan 8 (Fitur Platform, Izin Runtime, Kamera, dan Interface Palsu)
- `platform/Getar.kt` (`expect fun vibrate()`) + `Getar.android.kt` + `Getar.jvm.kt`
- `platform/LokasiKampus.kt`: `Gedung` dan `gedungTerdekat(x, y, daftar)`
- `platform/Pemberitahu.kt`: `interface Pemberitahu` + `PemberitahuPalsu` (`mutableListOf<String>()`)
- `platform/NotifikasiPemesanan.kt`: kontrak fitur platform kelompok (Notifikasi Pemesanan) + `NotifikasiPemesananPalsu`
- `ui/TombolFoto.kt` + `TombolFoto.android.kt` (izin `CAMERA`, 3 jalur izin, tombol `Settings.ACTION_APPLICATION_DETAILS_SETTINGS`) + `TombolFoto.jvm.kt` (fallback Desktop)
- `androidApp/src/main/AndroidManifest.xml`: `<uses-permission android:name="android.permission.CAMERA" />`
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan8Test.kt`

## Tabel Pola Fitur Platform
| Fitur | Diminta Kapan | Jika Ditolak | Di Desktop (JVM) | Versi Palsu (Unit Test) |
|---|---|---|---|---|
| Kamera / Foto Bukti (`TombolFoto`) | Saat tombol ambil foto diklik (`Manifest.permission.CAMERA`) | Tampilkan alasan lalu arahkan ke `Settings.ACTION_APPLICATION_DETAILS_SETTINGS` | Fallback file/tombol Desktop + `Toolkit.beep()` | Mengembalikan nama file foto contoh |
| Notifikasi Pengingat (`NotifikasiPemesanan` / `Pemberitahu`) | Saat pemesanan dikonfirmasi / laporan dikirim (`POST_NOTIFICATIONS` Android 13+) | Jadwal tetap tersimpan tanpa pop-up notifikasi sistem | Log konsol / toast non-blocking | `NotifikasiPemesananPalsu` / `PemberitahuPalsu` (`MutableList`) |

## Peta Navigasi
```text
NavigationBar (pindahTab: popUpTo startDestination + saveState + launchSingleTop + restoreState)
 ├── RuteDaftar (LayarUtama: Memuat / Kosong / Berhasil / Gagal + Coba lagi)
 │    ├── klik KartuLaporan ──> RuteDetail(id) (LayarDetail) ── Kembali ──> RuteDaftar
 │    └── klik + Buat Laporan ─> RuteForm (FormLaporanScreen + TombolFoto) ── "Laporan terkirim" ─> RuteDaftar
 ├── RutePeta (LayarPeta)
 │    └── klik lokasi ────────> RuteDetail(id) (LayarDetail) ── Kembali ──> RutePeta
 └── RuteProfil (LayarProfil)
```

## Cara Menjalankan
- **Desktop (JVM)**:
  ```bash
  ./gradlew :desktopApp:run
  ```
- **Build Android Debug APK**:
  ```bash
  ./gradlew :androidApp:assembleDebug
  ```
- **Unit Test (`commonTest` / `jvmTest`)**:
  ```bash
  ./gradlew :shared:jvmTest
  ```

## Tangkapan Layar Aplikasi
### Pertemuan 6 (Data API Live via Ktor Client)
![Screenshot P6 Desktop](screenshot-p6-desktop.png)

### Pertemuan 5 (Navigation Compose + BottomBar 3 Tab)
![Screenshot P5 Desktop](screenshot-p5-desktop.png)
