package id.lyytzy.lcam.domain.model

data class Photo(
    val id: String,
    val originalUri: String,
    val enhancedUri: String?,
    val createdAt: Long,
    val processingStatus: String
)

data class LutPreset(
    val id: String,
    val name: String,
    val category: String,
    val intensity: Float,
    val isFavorite: Boolean
)

data class EditAdjustments(
    val exposure: Float = 0f,
    val contrast: Float = 1f,
    val saturation: Float = 1f,
    val temperature: Float = 0f,
    val sharpness: Float = 0f,
    val lutIntensity: Float = 1f
)
