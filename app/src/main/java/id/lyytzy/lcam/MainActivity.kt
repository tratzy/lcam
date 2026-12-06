package id.lyytzy.lcam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.lyytzy.lcam.core.designsystem.LcamTheme
import id.lyytzy.lcam.core.navigation.LcamNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LcamTheme {
                LcamNavHost()
            }
        }
    }
}
