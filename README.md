# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 (`expect` / `actual`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/Platform.kt`: deklarasi `expect fun getPlatform(): Platform`
- `shared/src/androidMain/kotlin/com/example/laporkampus/Platform.android.kt`: implementasi `actual fun getPlatform()` untuk Android
- `shared/src/jvmMain/kotlin/com/example/laporkampus/Platform.jvm.kt`: implementasi `actual fun getPlatform()` untuk Desktop JVM
- `shared/src/commonMain/kotlin/com/example/laporkampus/Greeting.kt`: menampilkan `"Halo, M Faza Prasetyo!"` dan nama platform dari `expect`/`actual`

### Pertemuan 2 (Model, Null Safety, Coroutines, Flow, OOP)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/Laporan.kt`: `Laporan`, `StatusLaporan` (termasuk `Ditolak(alasan)`), `label()`, `ringkas()`, `adaFoto()` (tanpa `!!`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/PemesananLapangan.kt`: entitas utama tema kelompok 19 (Pemesanan Lapangan Olahraga)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/NetworkResult.kt`: `sealed class NetworkResult` (`Loading`, `Success`, `Error`) + `tanganiHasil()` dengan `when`
- `shared/src/commonMain/kotlin/com/example/laporkampus/coroutines/LaporanCoroutines.kt`: perbandingan berurutan vs `async`/`await` bersamaan, `async {}.await()`, dan `muatDetail` dengan `withContext(Dispatchers.IO)`
- `shared/src/commonMain/kotlin/com/example/laporkampus/flow/SumberLaporanPalsu.kt`: `aliranStatus`, perbaikan `map` + `filter`, dan `pantau()` dengan `copy(status = ...)`

### Pertemuan 3 (Compose Multiplatform, Layout, Modifier, LazyColumn, Collections)
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/SapaanPelapor.kt`: `SapaanPelapor` dan `TombolAksi` (`Button`, `OutlinedButton`, `TextButton`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/KomponenLaporan.kt`: `BarisLokasi` (`weight(2f)` / `weight(1f)`), `LabelStatus`, `FotoLaporan` (`Box` layering), `KotakUrutanPadding`, `KartuLaporan`
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/LayarDaftar.kt`: `LayarDaftar` (`spacedBy`, `SpaceBetween`, `Center`), `DaftarDenganColumnForEach`, `LayarUtama`
- `shared/src/commonMain/kotlin/com/example/laporkampus/util/Pertemuan3Util.kt`: fungsi `ulangi(kali, aksi)` dan `buatContohLaporan(200)`
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/Produk.kt`: latihan Collections `filter`, `sortedBy`, `map`

### Pertemuan 4 (State, State Hoisting, ViewModel, MVVM, StateFlow)
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/KolomTeks.kt`: komponen input *stateless* (`nilai` turun, `onUbah` naik)
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/FormLaporanUiState.kt`: `UiState` dengan properti terhitung `galatJudul` (judul min. 3 huruf) dan `bisaKirim`
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/FormLaporanViewModel.kt`: `ViewModel` dengan `StateFlow` dan `tandaiSelesaiDiproses()`
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/FormLaporanScreen.kt`: form terhubung ke `FormLaporanViewModel` + `LaunchedEffect`
- `shared/src/commonMain/kotlin/com/example/laporkampus/data/PenyimpananLaporan.kt`: `StateFlow` bersama (`daftar`, `cariLaporan(id)`, `ubahStatus(id, statusBaru)`, `tambah`)

### Pertemuan 5 (Navigation Compose, `@Serializable` Routes, BottomBar, Detail Screen)
- `shared/src/commonMain/kotlin/com/example/laporkampus/navigasi/Rute.kt`: 5 rute bertipe (`RuteDaftar`, `RuteDetail(id)`, `RuteForm`, `RutePeta`, `RuteProfil`) + `pindahTab()`
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/DetailUiState.kt` & `DetailViewModel.kt`: 3 keadaan (`Memuat`, `Ada`, `TidakDitemukan`) dengan pengamatan reaktif `cariLaporan(id)`
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/LayarDetail.kt`: layar detail laporan + tombol ubah status (`Diproses` / `Selesai`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/LayarTabTambahan.kt`: `LayarPeta` dan `LayarProfil` untuk menu bawah 3 tab
- `shared/src/commonMain/kotlin/com/example/laporkampus/App.kt`: `NavHost`, `NavigationBar` 3 tab, serta ekstraksi parameter dengan `toRoute<RuteDetail>()`
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan5Test.kt`: unit test serialisasi rute, `DetailViewModel`, dan `tandaiSelesaiDiproses()`

## Peta Navigasi
```text
NavigationBar (pindahTab: popUpTo startDestination + saveState + launchSingleTop + restoreState)
 ├── RuteDaftar (LayarUtama)
 │    ├── klik KartuLaporan ──> RuteDetail(id) (LayarDetail) ── Kembali ──> RuteDaftar
 │    └── klik + Buat Laporan ─> RuteForm (FormLaporanScreen) ── selesai ─> RuteDaftar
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
### Pertemuan 5 (Navigation Compose + BottomBar 3 Tab)
![Screenshot P5 Desktop](screenshot-p5-desktop.png)

### Pertemuan 4 (LayarUtama + FAB Buat Laporan)
![Screenshot P4 Desktop](screenshot-p4-desktop.png)

### Pertemuan 3 (LayarUtama Compose Multiplatform)
![Screenshot P3 Desktop](screenshot-p3-desktop.png)

### Pertemuan 1 (Expect/Actual Awal)
![Screenshot Desktop](screenshot-desktop.png)
