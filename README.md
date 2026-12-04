# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 – 9
- **P1 (`expect`/`actual`)**: `Platform.kt`, `Platform.android.kt`, `Platform.jvm.kt`, `Greeting.kt`
- **P2 (Model, Coroutines, Flow, OOP)**: `Laporan.kt`, `PemesananLapangan.kt`, `NetworkResult.kt`, `LaporanCoroutines.kt`, `SumberLaporanPalsu.kt`
- **P3 (Compose Layout, Modifier, LazyColumn)**: `SapaanPelapor.kt`, `KomponenLaporan.kt`, `LayarDaftar.kt`, `Pertemuan3Util.kt`, `Produk.kt`
- **P4 (State, State Hoisting, ViewModel, StateFlow)**: `KolomTeks.kt`, `FormLaporanUiState.kt`, `FormLaporanViewModel.kt`, `FormLaporanScreen.kt`, `PenyimpananLaporan.kt`
- **P5 (Navigation Compose, `@Serializable` Routes, BottomBar, Detail)**: `Rute.kt`, `DetailUiState.kt`, `DetailViewModel.kt`, `LayarDetail.kt`, `LayarTabTambahan.kt`
- **P6 (HTTP, REST, DTO, Ktor Client, 4 Keadaan Layar)**: `StatusHttp.kt`, `PesanError.kt`, `LaporanDto.kt`, `PemesananDto.kt`, `LaporanApi.kt`, `SumberLaporanJaringan.kt`, `DaftarUiState.kt`, `DaftarViewModel.kt`
- **P7 (Offline-First SQLDelight & Draf Otomatis)**:
  - `sqldelight/com/example/laporkampus/db/Laporan.sq` (`semua`, `byId`, `simpan`, `hapusSemua`) & `Draf.sq` (`ambilDraf`, `simpanDraf`, `hapusDraf`)
  - `db/DriverFactory.kt` (`expect`/`actual` Android `AndroidSqliteDriver` & Desktop JVM SQLite berkas `~/.laporkampus/lapor_kampus.db`)
  - `data/SumberLaporanOffline.kt`: `pantauSemua()`, `segarkan()` (ambil jaringan dulu baru transaksi lokal agar data aman saat mode pesawat), serta kelola draf form
  - `ui/FormLaporanViewModel.kt`: integrasi opsional penyimpanan & pemulihan draf otomatis
  - `shared/src/jvmTest/kotlin/com/example/laporkampus/Pertemuan7Test.kt`: uji `simpan` 2x + `executeAsList()`, persistensi berkas SQLite Desktop antar-sesi, dan ketahanan mode pesawat
- **P8 (Fitur Platform, Izin `CAMERA`, Interface Palsu)**: `Getar.kt`, `LokasiKampus.kt`, `Pemberitahu.kt`, `NotifikasiPemesanan.kt`, `TombolFoto.kt`
- **P9 (Prompt 4 Bagian, Structured Output Gemini, `AsistenPalsu`/`Gemini`/`Gagal`, `LayarAsisten`)**: `PromptBuilder.kt`, `GeminiDto.kt`, `AsistenLaporan.kt`, `AsistenUiState.kt`, `AsistenViewModel.kt`, `LayarAsisten.kt`

## Peta Navigasi
```text
NavigationBar (pindahTab: popUpTo startDestination + saveState + launchSingleTop + restoreState)
 ├── RuteDaftar (LayarUtama: Memuat / Kosong / Berhasil / Gagal + Coba lagi)
 │    ├── klik KartuLaporan ──> RuteDetail(id) (LayarDetail) ── Kembali ──> RuteDaftar
 │    └── klik + Buat Laporan ─> RuteForm (FormLaporanScreen + TombolFoto) ── "Laporan terkirim" ─> RuteDaftar
 ├── RutePeta (LayarPeta)
 │    └── klik lokasi ────────> RuteDetail(id) (LayarDetail) ── Kembali ──> RutePeta
 ├── RuteAsisten (LayarAsisten: Awal / Memuat / Berhasil KartuSaran / Gagal)
 │    └── klik Gunakan Saran ─> RuteForm
 └── RuteProfil (LayarProfil)
```

## Tangkapan Layar Aplikasi
### Pertemuan 9 (NavigationBar 4 Tab + Asisten)
![Screenshot P9 Desktop](screenshot-p9-desktop.png)

### Pertemuan 6 (Data API Live via Ktor Client)
![Screenshot P6 Desktop](screenshot-p6-desktop.png)
