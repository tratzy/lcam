# LCAM Architecture

## Layers

- **feature/** — Compose screens and ViewModels (MVVM)
- **domain/** — Use cases and models (to be expanded)
- **data/** — CameraX, Room, MediaStore, AI engines
- **processing/** — Pipeline, queue, export
- **core/** — Design system, navigation, utilities

## Camera Flow

1. `CameraScreen` binds CameraX Preview + ImageCapture.
2. Shutter calls `ImageCapture.takePicture` → saves original JPEG to `filesDir`.
3. Status moves through `ProcessingStatus`.
4. Later phases enqueue the file to `ImageProcessingPipeline` (denoise → enhance → LUT → export to MediaStore).

## Design System

Liquid Glass surfaces use RenderEffect blur on API 31+ and translucent fallback on lower versions. Blur is never applied continuously over the camera preview.
