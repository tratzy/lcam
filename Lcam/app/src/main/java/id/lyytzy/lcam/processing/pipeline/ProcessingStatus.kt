package id.lyytzy.lcam.processing.pipeline

enum class ProcessingStatus {
    CAPTURING,
    ANALYZING,
    DENOISING,
    ENHANCING,
    COLOR_GRADING,
    EXPORTING,
    COMPLETED,
    FAILED
}

interface ImageProcessingPipeline {
    suspend fun process(originalUri: String, onStatus: (ProcessingStatus) -> Unit): Result<String>
}
