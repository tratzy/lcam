package id.lyytzy.lcam.data.lut

import android.graphics.Bitmap
import android.util.Log

/**
 * 3D LUT engine interface.
 * Real .cube parser + trilinear interpolation (GPU preferred, CPU fallback)
 * will be implemented here. Currently a safe no-op that preserves the image.
 */
interface LutEngine {
    suspend fun applyLut(
        bitmap: Bitmap,
        lutFilePath: String,
        intensity: Float
    ): Bitmap
}

class CpuLutEngine : LutEngine {
    override suspend fun applyLut(
        bitmap: Bitmap,
        lutFilePath: String,
        intensity: Float
    ): Bitmap {
        // TODO Phase 4: Parse TITLE, LUT_3D_SIZE, DOMAIN_MIN/MAX and apply trilinear interpolation
        Log.d("LutEngine", "LUT application placeholder for $lutFilePath (intensity=$intensity)")
        return bitmap
    }
}
