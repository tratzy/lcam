# LUT Engine

## Specification Coverage

- Interface: `LutEngine`
- CPU fallback: `CpuLutEngine` (currently no-op, ready for implementation)
- Planned: full .cube parser (TITLE, LUT_3D_SIZE, DOMAIN_MIN, DOMAIN_MAX)
- Trilinear interpolation
- Intensity 0–100 %
- GPU path via RenderScript / RenderEffect or OpenGL ES when available

## Categories

Natural, Emerald Green, Forest, Cinematic, Film, Vintage, Portrait, Landscape, Warm, Cold, Moody, Black and White

Import, favorite, rename, and intensity are supported at the data layer (`LutEntity`).
