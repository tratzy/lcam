package id.lyytzy.lcam

import android.app.Application
import id.lyytzy.lcam.di.AppContainer

class LcamApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
