# Lcam

Aplikasi kamera Android (Kotlin, Jetpack Compose, CameraX) dengan desain Liquid Glass.
Tujuan akhir: AI computational photography + LUT profesional. Proyek dibangun bertahap.

## Status saat ini

| Fase | Isi | Status |
|---|---|---|
| 1 | Gradle, Compose, navigasi, design system Liquid Glass, DI manual | Kode ditulis |
| 2 | CameraX preview, shutter, flip, flash, zoom, tap-to-focus, MediaStore, deteksi kemampuan Camera2 | Kode ditulis |
| 3 | Interface pipeline + antrian proses serial (`PhotoProcessor`, `ProcessingQueue`) | Kerangka saja |
| 4-8 | LUT, AI, galeri/editor, cloud, optimasi | Belum dimulai |

**Penting:** belum ada model AI. `PassthroughPhotoProcessor` hanya meneruskan foto original dan
melaporkan `enhanced = false`. Tidak ada klaim enhancement AI aktif.

**Belum diverifikasi:** kode ini belum pernah di-build (lingkungan penulisan tidak memiliki Android SDK
dan akses jaringan). Jalankan build di Android Studio atau lewat GitHub Actions, lalu perbaiki error
jika ada sebelum lanjut ke fase berikutnya.

## Build

1. Buka folder ini di Android Studio (Ladybug atau lebih baru, JDK 17). Gradle wrapper akan dibuat
   otomatis, atau jalankan `gradle wrapper --gradle-version 8.9` sekali.
2. `./gradlew :app:testDebugUnitTest :app:assembleDebug`
3. APK debug: `app/build/outputs/apk/debug/`

Release signing memakai env var `LCAM_KEYSTORE_PATH`, `LCAM_KEYSTORE_PASSWORD`, `LCAM_KEY_ALIAS`,
`LCAM_KEY_PASSWORD`. Di GitHub, isi secrets `LCAM_KEYSTORE_BASE64` (keystore base64) dan tiga lainnya.

## Struktur

Lihat `docs/architecture.md`. Folder `ai-models/`, `lut-presets/`, dan `backend/` disiapkan untuk fase berikutnya.

## Catatan teknis

- Foto original disimpan ke `Pictures/Lcam` via MediaStore (Android 10+). Android 9 ke bawah menyimpan
  ke root `Pictures` karena `RELATIVE_PATH` tidak tersedia.
- Efek kaca memakai gradien translusen dan tepi highlight, bukan blur real-time di atas preview.
- Fitur belum ada di layar kamera: pemilih mode, kontrol Pro (ISO/shutter/WB), timer, grid, burst, RAW.
  Tombol hanya ditampilkan jika fungsinya sudah ada.
