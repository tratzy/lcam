package id.lyytzy.lcam.core.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Permukaan kaca dasar. Sengaja TIDAK memakai blur real-time di atas preview kamera
 * (mahal di API 26+); efek kaca dibuat dari gradien translusen + tepi highlight.
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    selected: Boolean = false,
    content: @Composable BoxScope.() -> Unit,
) {
    val topAlpha = if (selected) 0.38f else 0.22f
    val bottomAlpha = if (selected) 0.22f else 0.08f
    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color.White.copy(alpha = topAlpha),
                        Color.White.copy(alpha = bottomAlpha),
                    ),
                ),
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(listOf(GlassColors.EdgeHighlight, GlassColors.EdgeShadow)),
                shape = shape,
            ),
        content = content,
    )
}

/** Shared glass card API for both the basic surface and camera-overlay call sites. */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    isDark: Boolean = true,
    cornerRadius: Dp = LcamGlassTokens.radiusMedium,
    blurRadius: Float = LcamGlassTokens.blurMedium,
    content: @Composable BoxScope.() -> Unit,
) {
    val surfaceColor = if (isDark) LcamGlassTokens.Dark.glassSurface else LcamGlassTokens.Light.glassSurface
    val borderColor = if (isDark) LcamGlassTokens.Dark.border else LcamGlassTokens.Light.border
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(surfaceColor)
            .border(0.6.dp, borderColor, RoundedCornerShape(cornerRadius)),
        content = content,
    )
}

/** Shared capsule API; supports both the dark/light overlay and selected-state call sites. */
@Composable
fun GlassCapsule(
    modifier: Modifier = Modifier,
    isDark: Boolean = true,
    onClick: (() -> Unit)? = null,
    selected: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
    content: @Composable RowScope.() -> Unit,
) {
    val surfaceColor = if (isDark) LcamGlassTokens.Dark.glassSurface else LcamGlassTokens.Light.glassSurface
    val borderColor = if (isDark) LcamGlassTokens.Dark.border else LcamGlassTokens.Light.border
    val clickable = if (onClick != null) Modifier.clickable(role = Role.Button, onClick = onClick) else Modifier
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(surfaceColor)
            .border(0.6.dp, borderColor, CircleShape)
            .then(clickable)
            .padding(contentPadding),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            content = content,
        )
    }
}

@Composable
fun GlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
) {
    GlassCapsule(modifier = modifier, onClick = onClick, selected = selected) {
        Text(
            text = text,
            color = GlassColors.TextPrimary,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
        )
    }
}
