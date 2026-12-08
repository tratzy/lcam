package id.lyytzy.lcam.domain.repository

import id.lyytzy.lcam.domain.model.Photo
import kotlinx.coroutines.flow.Flow

interface PhotoRepository {
    suspend fun saveOriginal(originalPath: String, width: Int, height: Int, size: Long): String
    suspend fun updateEnhanced(photoId: String, enhancedPath: String)
    fun observePhotos(): Flow<List<Photo>>
    suspend fun getPhoto(id: String): Photo?
}

interface LutRepository {
    suspend fun importLut(name: String, filePath: String, category: String)
    suspend fun setFavorite(id: String, favorite: Boolean)
    suspend fun delete(id: String)
}

interface ProcessingRepository {
    suspend fun enqueueJob(photoId: String, mode: String)
    suspend fun updateStatus(jobId: String, status: String, progress: Float, error: String? = null)
}
