package id.lyytzy.lcam.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(photo: PhotoEntity)

    @Query("SELECT * FROM photos ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<PhotoEntity>>

    @Query("SELECT * FROM photos WHERE id = :id")
    suspend fun getById(id: String): PhotoEntity?
}

@Dao
interface LutDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(lut: LutEntity)

    @Query("SELECT * FROM luts ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<LutEntity>>
}

@Dao
interface ProcessingJobDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(job: ProcessingJobEntity)

    @Query("SELECT * FROM processing_jobs WHERE photoId = :photoId")
    fun observeByPhoto(photoId: String): Flow<List<ProcessingJobEntity>>
}
