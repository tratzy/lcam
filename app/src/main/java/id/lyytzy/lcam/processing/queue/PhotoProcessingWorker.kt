package id.lyytzy.lcam.processing.queue

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import id.lyytzy.lcam.processing.pipeline.DefaultImageProcessingPipeline
import id.lyytzy.lcam.processing.pipeline.ProcessingStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * WorkManager worker for background processing that survives process death.
 * Used for heavier AI jobs. Immediate post-shutter processing can stay in coroutine.
 */
class PhotoProcessingWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val originalPath = inputData.getString("originalPath") ?: return@withContext Result.failure()
        val pipeline = DefaultImageProcessingPipeline(applicationContext)

        val result = pipeline.process(originalPath) { status ->
            setProgress(workDataOf("status" to status.name))
        }

        if (result.isSuccess) Result.success() else Result.failure()
    }
}
