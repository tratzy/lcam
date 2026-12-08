package id.lyytzy.lcam.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        PhotoEntity::class,
        LutEntity::class,
        EditHistoryEntity::class,
        ProcessingJobEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class LcamDatabase : RoomDatabase() {
    abstract fun photoDao(): PhotoDao
    abstract fun lutDao(): LutDao
    abstract fun processingJobDao(): ProcessingJobDao
}
