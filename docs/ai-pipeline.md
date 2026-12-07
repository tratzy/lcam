# AI Processing Pipeline

## Current Status (Phase 5 Foundation)

- `ImageProcessingPipeline` interface defined.
- `DefaultImageProcessingPipeline` performs safe bitmap pass-through with clear status transitions.
- Real TFLite / ONNX models are **not** included. Place licensed models in `ai-models/` and replace the placeholder steps.
- Fallback always preserves the original file.
- Processing is designed to run on background dispatcher.

## Planned Steps

1. CAPTURING (CameraX)
2. ANALYZING (scene recognition placeholder)
3. DENOISING (model)
4. ENHANCING (detail + exposure + sharpen)
5. COLOR_GRADING (LutEngine)
6. EXPORTING (MediaStoreExporter)
7. COMPLETED / FAILED

## Profiles

- FAST / BALANCED / QUALITY will select different model sizes or skip steps when device capability is limited.
