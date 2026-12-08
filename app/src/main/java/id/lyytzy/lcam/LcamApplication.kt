package id.lyytzy.lcam

import android.app.Application
import androidx.room.Room
import id.lyytzy.lcam.data.local.LcamDatabase
import id.lyytzy.lcam.di.AppContainer

class LcamApplication : Application() {
    lateinit var container: AppContainer
        private set

    lateinit var database: LcamDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        database = Room.databaseBuilder(
            applicationContext,
            LcamDatabase::class.java,
            "lcam.db"
        ).fallbackToDestructiveMigration().build()
    }
}
