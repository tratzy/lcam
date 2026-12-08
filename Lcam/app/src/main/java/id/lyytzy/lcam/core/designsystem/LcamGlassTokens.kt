package id.lyytzy.lcam.core.designsystem

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object LcamGlassTokens {
    val radiusSmall = 12.dp
    val radiusMedium = 20.dp
    val radiusLarge = 28.dp
    val radiusCapsule = 100.dp
    val radiusShutter = 36.dp

    const val blurLight = 12f
    const val blurMedium = 24f

    val springBouncy = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )

    val accentMint = Color(0xFF6EE7B7)

    object Dark {
        val glassSurface = Color.Black.copy(alpha = 0.42f)
        val glassHighlight = Color.White.copy(alpha = 0.14f)
        val textPrimary = Color.White
        val textSecondary = Color.White.copy(alpha = 0.62f)
        val border = Color.White.copy(alpha = 0.18f)
    }

    object Light {
        val glassSurface = Color.White.copy(alpha = 0.55f)
        val textPrimary = Color(0xFF1F2937)
        val border = Color.White.copy(alpha = 0.6f)
    }
}
