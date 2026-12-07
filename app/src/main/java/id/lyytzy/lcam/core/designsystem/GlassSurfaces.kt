package id.lyytzy.lcam.core.designsystem

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    isDark: Boolean = true,
    cornerRadius: Dp = LcamGlassTokens.radiusMedium,
    blurRadius: Float = LcamGlassTokens.blurMedium,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val surface = if (isDark) LcamGlassTokens.Dark.glassSurface else LcamGlassTokens.Light.glassSurface
    val borderColor = if (isDark) LcamGlassTokens.Dark.border else LcamGlassTokens.Light.border
    val highlight = if (isDark) LcamGlassTokens.Dark.glassHighlight else Color.White.copy(alpha = 0.45f)

    Box(
        modifier = modifier
            .clip(shape)
            .then(
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    Modifier.graphicsLayer {
                        renderEffect = RenderEffect
                            .createBlurEffect(blurRadius, blurRadius, Shader.TileMode.CLAMP)
                            .asComposeRenderEffect()
                    }
                } else Modifier
            )
            .background(surface)
            .border(0.6.dp, borderColor, shape)
            .drawWithContent {
                drawContent()
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(highlight, Color.Transparent),
                        start = Offset.Zero,
                        end = Offset(size.width * 0.6f, size.height * 0.4f)
                    ),
                    alpha = 0.5f
                )
            }
    ) {
        content()
    }
}

@Composable
fun GlassCapsule(
    modifier: Modifier = Modifier,
    isDark: Boolean = true,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val clickable = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    GlassCard(
        modifier = modifier.then(clickable),
        isDark = isDark,
        cornerRadius = LcamGlassTokens.radiusCapsule,
        blurRadius = LcamGlassTokens.blurLight
    ) {
        Box(Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            content()
        }
    }
}
