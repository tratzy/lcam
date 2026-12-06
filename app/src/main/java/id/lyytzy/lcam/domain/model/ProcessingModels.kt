package id.lyytzy.lcam.domain.model

/** Status pemrosesan foto sesuai spesifikasi. */
enum class ProcessingStatus {
    CAPTURING,
    ANALYZING,
    DENOISING,
    ENHANCING,
    COLOR_GRADING,
    EXPORTING,
    COMPLETED,
    FAILED,
}

enum class ProcessingProfile { FAST, BALANCED, QUALITY }

/** Permintaan proses untuk satu foto original yang sudah tersimpan. URI disimpan sebagai String agar domain bebas Android. */
data class ProcessingRequest(
    val jobId: Long,
    val originalUri: String,
    val profile: ProcessingProfile = ProcessingProfile.BALANCED,
)

data class ProcessingResult(
    val outputUri: String,
    /** true hanya jika foto benar-benar diubah oleh pipeline enhancement. */
    val enhanced: Boolean,
)

data class ProcessingState(
    val jobId: Long,
    val originalUri: String,
    val status: ProcessingStatus,
    val progress: Float = 0f,
    val errorMessage: String? = null,
    val enhanced: Boolean = false,
)
