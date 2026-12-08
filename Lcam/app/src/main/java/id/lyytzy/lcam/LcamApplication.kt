package id.lyytzy.lcam

import android.app.Application
import androidx.room.Room
import id.lyytzy.lcam.data.local.LcamDatabase

class LcamApplication : Application() {
    lateinit var database: LcamDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            LcamDatabase::class.java,
            "lcam.db"
        ).fallbackToDestructiveMigration().build()
    }
}
