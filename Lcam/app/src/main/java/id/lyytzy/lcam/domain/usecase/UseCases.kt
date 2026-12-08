package id.lyytzy.lcam.domain.usecase

import id.lyytzy.lcam.domain.repository.PhotoRepository
import id.lyytzy.lcam.processing.pipeline.ImageProcessingPipeline
import id.lyytzy.lcam.processing.pipeline.ProcessingStatus

class ProcessPhotoUseCase(
    private val pipeline: ImageProcessingPipeline,
    private val photoRepository: PhotoRepository
) {
    suspend operator fun invoke(originalPath: String, onStatus: (ProcessingStatus) -> Unit): Result<String> {
        onStatus(ProcessingStatus.ANALYZING)
        val result = pipeline.process(originalPath, onStatus)
        result.onSuccess { enhancedPath ->
            // In full impl: photoRepository.updateEnhanced(...)
        }
        return result
    }
}

class CapturePhotoUseCase(
    private val photoRepository: PhotoRepository
) {
    suspend operator fun invoke(path: String, width: Int, height: Int, size: Long): String {
        return photoRepository.saveOriginal(path, width, height, size)
    }
}
