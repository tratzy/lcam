# Arsitektur Lcam

Clean Architecture + MVVM. Package dasar: `id.lyytzy.lcam`.

| Package | Tanggung jawab |
|---|---|
| `core/designsystem` | Tema dan komponen Liquid Glass (GlassSurface, GlassCard, GlassCapsule, GlassButton, GlassShutterButton, GlassNavigationBar) |
| `core/navigation` | NavHost 5 tujuan: Kamera, Galeri, AI Studio, LUT, Setelan |
| `data/camera` | `CameraEngine`: bind CameraX, kontrol zoom/flash/fokus, simpan ke MediaStore, baca `CameraCharacteristics` |
| `domain/model` | Model murni Kotlin: `ProcessingStatus`, `ProcessingRequest`, `ProcessingState` |
| `processing/pipeline` | Interface `PhotoProcessor` dan `PassthroughPhotoProcessor` (tanpa AI) |
| `processing/queue` | `ProcessingQueue`: antrian serial, status via `StateFlow` |
| `feature/camera` | `CameraScreen` + `CameraViewModel` |
| `di` | `AppContainer` (DI manual; dapat diganti Hilt nanti) |

## Alur foto saat ini

Shutter -> `CameraEngine.takePicture` menyimpan original ke MediaStore -> `ProcessingQueue.submit`
-> `PhotoProcessor` -> status ditampilkan di UI. Original tidak pernah ditimpa; jika proses gagal,
original tetap ada.

## Belum ada

Room, WorkManager (persistensi antrian), LUT engine, model AI, galeri, editor, backend cloud.
Folder `ai-models/`, `lut-presets/`, `backend/` masih kosong dan disiapkan untuk fase tersebut.
