package id.lyytzy.lcam.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "photos")
data class PhotoEntity(
    @PrimaryKey val id: String,
    val originalUri: String,
    val enhancedUri: String? = null,
    val createdAt: Long,
    val width: Int,
    val height: Int,
    val fileSize: Long,
    val sceneType: String? = null,
    val processingStatus: String
)

@Entity(tableName = "luts")
data class LutEntity(
    @PrimaryKey val id: String,
    val name: String,
    val fileUri: String,
    val category: String,
    val intensity: Float = 1f,
    val isFavorite: Boolean = false,
    val createdAt: Long
)

@Entity(tableName = "edit_history")
data class EditHistoryEntity(
    @PrimaryKey val id: String,
    val photoId: String,
    val adjustmentsJson: String,
    val lutId: String? = null,
    val createdAt: Long
)

@Entity(tableName = "processing_jobs")
data class ProcessingJobEntity(
    @PrimaryKey val id: String,
    val photoId: String,
    val status: String,
    val progress: Float = 0f,
    val processingMode: String, // FAST / BALANCED / QUALITY
    val errorMessage: String? = null,
    val createdAt: Long
)
