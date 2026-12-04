# LaporKampusKMP - Latihan Kotlin Multiplatform

- **Nama**: M Faza Prasetyo
- **NIM**: 124140204
- **Target terverifikasi**: Desktop (JVM) dijalankan, Android (`:androidApp:assembleDebug`) berhasil di-build

## Ringkasan Implementasi (`expect` / `actual`)
- `shared/src/commonMain/kotlin/com/example/laporkampus/Platform.kt`: deklarasi `expect fun getPlatform(): Platform`
- `shared/src/androidMain/kotlin/com/example/laporkampus/Platform.android.kt`: implementasi `actual fun getPlatform()` untuk Android
- `shared/src/jvmMain/kotlin/com/example/laporkampus/Platform.jvm.kt`: implementasi `actual fun getPlatform()` untuk Desktop JVM
- `shared/src/commonMain/kotlin/com/example/laporkampus/Greeting.kt` & `App.kt`: menampilkan `"Halo, M Faza Prasetyo!"`, `"NIM: 124140204"`, dan nama platform dari `expect`/`actual`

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
