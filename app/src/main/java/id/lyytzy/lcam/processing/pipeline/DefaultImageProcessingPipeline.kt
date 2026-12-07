package id.lyytzy.lcam.processing.pipeline

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

/**
 * Basic offline processing pipeline.
 * Currently applies lightweight bitmap operations as fallback.
 * Real TFLite / ONNX models should replace the placeholder steps
 * when valid licensed models are added to ai-models/.
 */
class DefaultImageProcessingPipeline(
    private val context: Context
) : ImageProcessingPipeline {

    override suspend fun process(
        originalUri: String,
        onStatus: (ProcessingStatus) -> Unit
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            onStatus(ProcessingStatus.ANALYZING)
            val originalFile = File(originalUri)
            if (!originalFile.exists()) {
                return@withContext Result.failure(IllegalArgumentException("Original file missing"))
            }

            val bitmap = BitmapFactory.decodeFile(originalFile.absolutePath)
                ?: return@withContext Result.failure(IllegalStateException("Failed to decode bitmap"))

            onStatus(ProcessingStatus.DENOISING)
            // Placeholder: real denoise model would run here
            val denoised = bitmap // replace with model inference

            onStatus(ProcessingStatus.ENHANCING)
            // Placeholder: exposure / detail recovery / sharpen
            val enhanced = denoised

            onStatus(ProcessingStatus.COLOR_GRADING)
            // LUT application happens in separate engine
            val graded = enhanced

            onStatus(ProcessingStatus.EXPORTING)
            val enhancedFile = File(
                context.filesDir,
                "LCAM_ENHANCED_${originalFile.nameWithoutExtension}.jpg"
            )
            FileOutputStream(enhancedFile).use { out ->
                graded.compress(Bitmap.CompressFormat.JPEG, 95, out)
            }

            onStatus(ProcessingStatus.COMPLETED)
            Result.success(enhancedFile.absolutePath)
        } catch (e: Exception) {
            Log.e("ProcessingPipeline", "Processing failed", e)
            onStatus(ProcessingStatus.FAILED)
            Result.failure(e)
        }
    }
}
