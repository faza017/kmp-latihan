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
- `shared/src/commonMain/kotlin/com/example/laporkampus/ui/LayarDaftar.kt`: `LayarDaftar` (`spacedBy`, `SpaceBetween`, `Center`), `DaftarDenganColumnForEach`, `LayarUtama` (`LazyColumn` dengan 200 contoh laporan, filter belum selesai, urutan terbaru di atas)
- `shared/src/commonMain/kotlin/com/example/laporkampus/util/Pertemuan3Util.kt`: fungsi `ulangi(kali, aksi)` dan `buatContohLaporan(200)`
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/Produk.kt`: latihan Collections `filter`, `sortedBy`, `map`
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan3Test.kt`: unit test untuk `ulangi`, 200 laporan, filter/sort, dan `Produk`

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
### Pertemuan 3 (LayarUtama Compose Multiplatform)
![Screenshot P3 Desktop](screenshot-p3-desktop.png)

### Pertemuan 1 (Expect/Actual Awal)
![Screenshot Desktop](screenshot-desktop.png)
