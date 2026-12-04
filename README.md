# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build
- **Code Coverage (`:shared:koverLog`)**: `47.8488%` (45 unit & UI test lulus di `:shared:jvmTest`)

## Ringkasan Implementasi

### Pertemuan 1 – 9
- **P1 (`expect`/`actual`)**: `Platform.kt`, `Platform.android.kt`, `Platform.jvm.kt`, `Greeting.kt`
- **P2 (Model, Coroutines, Flow, OOP)**: `Laporan.kt`, `PemesananLapangan.kt`, `NetworkResult.kt`, `LaporanCoroutines.kt`, `SumberLaporanPalsu.kt`
- **P3 (Compose Layout, Modifier, LazyColumn)**: `SapaanPelapor.kt`, `KomponenLaporan.kt`, `LayarDaftar.kt`, `Pertemuan3Util.kt`, `Produk.kt`
- **P4 (State, State Hoisting, ViewModel, StateFlow)**: `KolomTeks.kt`, `FormLaporanUiState.kt`, `FormLaporanViewModel.kt`, `FormLaporanScreen.kt`, `PenyimpananLaporan.kt`
- **P5 (Navigation Compose, `@Serializable` Routes, BottomBar, Detail)**: `Rute.kt`, `DetailUiState.kt`, `DetailViewModel.kt`, `LayarDetail.kt`, `LayarTabTambahan.kt`
- **P6 (HTTP, REST, DTO, Ktor Client, 4 Keadaan Layar)**: `StatusHttp.kt`, `PesanError.kt`, `LaporanDto.kt`, `PemesananDto.kt`, `LaporanApi.kt`, `SumberLaporanJaringan.kt`, `DaftarUiState.kt`, `DaftarViewModel.kt`
- **P7 (Offline-First SQLDelight & Draf Otomatis)**: `Laporan.sq`, `Draf.sq`, `DriverFactory.kt`, `SumberLaporanOffline.kt`, draf otomatis `FormLaporanViewModel`
- **P8 (Fitur Platform, Izin `CAMERA`, Interface Palsu)**: `Getar.kt`, `LokasiKampus.kt`, `Pemberitahu.kt`, `NotifikasiPemesanan.kt`, `TombolFoto.kt`
- **P9 (Prompt 4 Bagian, Structured Output Gemini, `AsistenPalsu`/`Gemini`/`Gagal`, `LayarAsisten`)**: `PromptBuilder.kt`, `GeminiDto.kt`, `AsistenLaporan.kt`, `AsistenUiState.kt`, `AsistenViewModel.kt`, `LayarAsisten.kt`

### Pertemuan 10 (Unit Test, Fake, Compose UI Test, Koin DI, Kover Coverage)
- `data/SumberKirimLaporan.kt`: kontrak `SumberKirimLaporan`, `SumberLaporanPalsuUji`, dan `SumberPemesananUji` (fake tema kelompok dengan mode gagal yang bisa diatur)
- `di/ModulAplikasi.kt`: modul Koin `dataModule`, `uiModule`, dan `modulAplikasi`, dipasang lewat `KoinApplication` di `App.kt` dan `koinViewModel()` di setiap layar (`LayarUtama`, `FormLaporanScreen`, `LayarDetail`, `LayarAsisten`)
- `latihan/LatihanP10.kt`: kelas latihan `Counter`, `LogSink`, `FakeLogSink`, `SessionLogger`, dan `latihanKoinModule`
- `commonTest/Pertemuan10Test.kt`: 4 test AAA `bisaKirim`, fake `SumberPemesananUji`, 2 test `FormLaporanViewModel`, 3 test `AsistenViewModel`
- `commonTest/ModulAplikasiTest.kt`: uji DI Koin dengan `modulUji` dan `stopKoin()`
- `commonTest/HandsOnP10Test.kt`: `CounterTest`, `SessionLoggerTest`, dan `KoinModuleTest`
- `jvmTest/FormLaporanUiTest.kt`: UI test Compose Multiplatform memakai `runComposeUiTest`

## Cara Menjalankan
- **Desktop (JVM)**: `./gradlew :desktopApp:run`
- **Unit Test & Coverage**: `./gradlew :shared:jvmTest :shared:koverLog`
- **Build Android Debug APK**: `./gradlew :androidApp:assembleDebug`

## Tangkapan Layar Aplikasi
### Pertemuan 9 (NavigationBar 4 Tab + Asisten)
![Screenshot P9 Desktop](screenshot-p9-desktop.png)

### Pertemuan 6 (Data API Live via Ktor Client)
![Screenshot P6 Desktop](screenshot-p6-desktop.png)
