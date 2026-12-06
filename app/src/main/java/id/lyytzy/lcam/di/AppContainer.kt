package id.lyytzy.lcam.di

import android.content.Context
import id.lyytzy.lcam.data.camera.CameraEngine
import id.lyytzy.lcam.processing.pipeline.PassthroughPhotoProcessor
import id.lyytzy.lcam.processing.pipeline.PhotoProcessor
import id.lyytzy.lcam.processing.queue.ProcessingQueue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/**
 * Dependency container manual (tanpa kapt/KSP) agar build awal stabil.
 * Bisa dimigrasikan ke Hilt tanpa mengubah kelas lain karena semua dependency diberikan lewat constructor.
 */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    val cameraEngine: CameraEngine = CameraEngine(appContext)

    // Saat ini belum ada model AI: processor hanya meneruskan foto original (enhanced = false).
    val photoProcessor: PhotoProcessor = PassthroughPhotoProcessor()

    val processingQueue: ProcessingQueue = ProcessingQueue(photoProcessor, appScope)
}
