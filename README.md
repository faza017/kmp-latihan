# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi

### Pertemuan 1 (`expect` / `actual`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/Platform.kt`: deklarasi `expect fun getPlatform(): Platform`
- `shared/src/androidMain/kotlin/com/example/laporkampus/Platform.android.kt`: implementasi `actual fun getPlatform()` untuk Android
- `shared/src/jvmMain/kotlin/com/example/laporkampus/Platform.jvm.kt`: implementasi `actual fun getPlatform()` untuk Desktop JVM
- `shared/src/commonMain/kotlin/com/example/laporkampus/Greeting.kt` & `App.kt`: menampilkan `"Halo, M Faza Prasetyo!"`, `"NIM: 124140204"`, dan nama platform dari `expect`/`actual`

### Pertemuan 2 (Model, Null Safety, Coroutines, Flow, OOP)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/Laporan.kt`: `Laporan`, `StatusLaporan` (termasuk `Ditolak(alasan)`), `label()`, `ringkas()`, `adaFoto()` (tanpa `!!`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/PemesananLapangan.kt`: entitas utama tema kelompok 19 (Pemesanan Lapangan Olahraga)
- `shared/src/commonMain/kotlin/com/example/laporkampus/model/NetworkResult.kt`: `sealed class NetworkResult` (`Loading`, `Success`, `Error`) + `tanganiHasil()` dengan `when`
- `shared/src/commonMain/kotlin/com/example/laporkampus/coroutines/LaporanCoroutines.kt`: perbandingan berurutan vs `async`/`await` bersamaan, `async {}.await()`, dan `muatDetail` dengan `withContext(Dispatchers.IO)`
- `shared/src/commonMain/kotlin/com/example/laporkampus/flow/SumberLaporanPalsu.kt`: `aliranStatus`, perbaikan `map` + `filter`, dan `pantau()` dengan `copy(status = ...)`
- `shared/src/commonTest/kotlin/com/example/laporkampus/Pertemuan2Test.kt`: unit test verifikasi seluruh modul P2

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
![Screenshot Desktop](screenshot-desktop.png)
