# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 (`expect` / `actual`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/Platform.kt`: deklarasi `expect fun getPlatform(): Platform`
- `shared/src/androidMain/kotlin/com/example/laporkampus/Platform.android.kt`: implementasi `actual fun getPlatform()` untuk Android
- `shared/src/jvmMain/kotlin/com/example/laporkampus/Platform.jvm.kt`: implementasi `actual fun getPlatform()` untuk Desktop JVM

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
- **Engine Ktor**: `ktor-client-okhttp` (`androidMain`) dan `ktor-client-cio` (`jvmMain`), plus `<uses-permission android:name="android.permission.INTERNET" />` di `AndroidManifest.xml`
- `jaringan/StatusHttp.kt`: `artiStatus(kode)` termasuk cabang `3xx` (`300..399`)
- `jaringan/PesanError.kt`: `pesanUntuk(galat)` untuk error jaringan/HTTP/serialisasi/mode pesawat
- `jaringan/LaporanDto.kt` & `PemesananDto.kt`: DTO `@Serializable` + `keLaporan()`
- `jaringan/LaporanApi.kt`: `buatClient()` (`ignoreUnknownKeys`, timeout 10 detik) dan `LaporanApi` (`ambilSemua`, `ambilSatu`, `kirim`)
- `data/SumberLaporanJaringan.kt`: repository jaringan untuk muat daftar, ambil detail, dan kirim laporan (`"Laporan terkirim"`)
- `ui/DaftarUiState.kt` & `DaftarViewModel.kt`: `sealed interface` dengan 4 keadaan (`Memuat`, `Kosong`, `Berhasil`, `Gagal`)
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan6Test.kt`: unit test REST/DTO, error `ignoreUnknownKeys = false`, dan Ktor live/offline

## Peta Navigasi
```text
NavigationBar (pindahTab: popUpTo startDestination + saveState + launchSingleTop + restoreState)
 ├── RuteDaftar (LayarUtama: Memuat / Kosong / Berhasil / Gagal + Coba lagi)
 │    ├── klik KartuLaporan ──> RuteDetail(id) (LayarDetail) ── Kembali ──> RuteDaftar
 │    └── klik + Buat Laporan ─> RuteForm (FormLaporanScreen -> sumber.kirim) ── "Laporan terkirim" ─> RuteDaftar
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
