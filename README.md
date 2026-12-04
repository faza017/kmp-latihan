# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 – 8
- **P1 (`expect`/`actual`)**: `Platform.kt`, `Platform.android.kt`, `Platform.jvm.kt`, `Greeting.kt`
- **P2 (Model, Coroutines, Flow, OOP)**: `Laporan.kt`, `PemesananLapangan.kt`, `NetworkResult.kt`, `LaporanCoroutines.kt`, `SumberLaporanPalsu.kt`
- **P3 (Compose Layout, Modifier, LazyColumn)**: `SapaanPelapor.kt`, `KomponenLaporan.kt`, `LayarDaftar.kt`, `Pertemuan3Util.kt`, `Produk.kt`
- **P4 (State, State Hoisting, ViewModel, StateFlow)**: `KolomTeks.kt`, `FormLaporanUiState.kt`, `FormLaporanViewModel.kt`, `FormLaporanScreen.kt`, `PenyimpananLaporan.kt`
- **P5 (Navigation Compose, `@Serializable` Routes, BottomBar, Detail)**: `Rute.kt`, `DetailUiState.kt`, `DetailViewModel.kt`, `LayarDetail.kt`, `LayarTabTambahan.kt`
- **P6 (HTTP, REST, DTO, Ktor Client, 4 Keadaan Layar)**: `StatusHttp.kt`, `PesanError.kt`, `LaporanDto.kt`, `PemesananDto.kt`, `LaporanApi.kt`, `SumberLaporanJaringan.kt`, `DaftarUiState.kt`, `DaftarViewModel.kt`
- **P8 (Fitur Platform, Izin `CAMERA`, Interface Palsu)**: `Getar.kt`, `LokasiKampus.kt`, `Pemberitahu.kt`, `NotifikasiPemesanan.kt`, `TombolFoto.kt`

### Pertemuan 9 (Prompt 4 Bagian, Structured Output Gemini, `AsistenPalsu`/`Gemini`/`Gagal`, `LayarAsisten`)
- `ai/PromptBuilder.kt`: `susunPromptLaporan` & `susunPromptPemesanan` (4 bagian: Peran, Tugas, Batasan & Keamanan anti *prompt injection*, Format Keluaran)
- `ai/GeminiDto.kt`: `Skema`, `SKEMA_SARAN`, `SaranLaporan`, `GeminiRequest`, `GeminiGenerationConfig`, `GeminiResponse`
- `ai/AsistenLaporan.kt`: kontrak `AsistenLaporan` dengan `AsistenPalsu`, `AsistenGemini` (model `gemini-2.5-flash`), dan `AsistenGagal`
- `ui/AsistenUiState.kt`, `ui/AsistenViewModel.kt`, `ui/LayarAsisten.kt` (`KartuSaran` + 4 keadaan `Awal`, `Memuat`, `Berhasil`, `Gagal`)
- `navigasi/Rute.kt` & `App.kt`: tab keempat `Asisten` (`RuteAsisten`)
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan9Test.kt`: 10 kasus uji termasuk ketahanan *prompt injection* dan `AsistenGagal`
- **Keamanan Kunci API**: tidak ada kunci API asli yang disimpan di kode sumber atau di-commit ke Git (`local.properties` diabaikan oleh `.gitignore`).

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
