package id.lyytzy.lcam.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object GlassColors {
    val Background = Color(0xFF05070A)
    val Fill = Color.White.copy(alpha = 0.16f)
    val FillSelected = Color.White.copy(alpha = 0.32f)
    val EdgeHighlight = Color.White.copy(alpha = 0.55f)
    val EdgeShadow = Color.White.copy(alpha = 0.08f)
    val TextPrimary = Color.White
    val TextSecondary = Color.White.copy(alpha = 0.7f)
    val Accent = Color(0xFF4DE3A8)
    val Error = Color(0xFFFF6B6B)
}

private val LcamDarkColors = darkColorScheme(
    primary = GlassColors.Accent,
    background = GlassColors.Background,
    surface = GlassColors.Background,
    onBackground = GlassColors.TextPrimary,
    onSurface = GlassColors.TextPrimary,
    error = GlassColors.Error,
)

/** Lcam selalu memakai tema gelap: UI kamera harus tidak mengganggu pratinjau. */
@Composable
fun LcamTheme(content: @Composable () -> Unit) {
    @Suppress("UNUSED_VARIABLE")
    val systemDark = isSystemInDarkTheme()
    MaterialTheme(colorScheme = LcamDarkColors, content = content)
}
