package id.lyytzy.lcam.core.designsystem

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun GlassShutterButton(
    onCapture: () -> Unit,
    modifier: Modifier = Modifier,
    isRecording: Boolean = false
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.86f else 1f,
        animationSpec = LcamGlassTokens.springBouncy,
        label = "shutter"
    )

    Box(
        modifier = modifier
            .size(80.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        pressed = true
                        tryAwaitRelease()
                        pressed = false
                        onCapture()
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        GlassCard(
            modifier = Modifier.size(80.dp),
            isDark = true,
            cornerRadius = LcamGlassTokens.radiusShutter,
            blurRadius = LcamGlassTokens.blurLight
        ) {}
        GlassCard(
            modifier = Modifier.size(64.dp),
            isDark = true,
            cornerRadius = 32.dp
        ) {}
    }
}

@Composable
fun GlassSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    label: String = ""
) {
    if (label.isNotEmpty()) {
        Text(label, color = LcamGlassTokens.Dark.textSecondary)
    }
    Slider(
        value = value,
        onValueChange = onValueChange,
        valueRange = valueRange,
        modifier = modifier,
        colors = SliderDefaults.colors(
            thumbColor = Color.White,
            activeTrackColor = LcamGlassTokens.accentMint.copy(alpha = 0.8f),
            inactiveTrackColor = Color.White.copy(alpha = 0.2f)
        )
    )
}
