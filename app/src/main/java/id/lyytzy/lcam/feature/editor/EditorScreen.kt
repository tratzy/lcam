package id.lyytzy.lcam.feature.editor

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens
import id.lyytzy.lcam.domain.model.EditAdjustments

@Composable
fun EditorScreen(
    photoId: String,
    onBack: () -> Unit,
    onSave: (EditAdjustments) -> Unit
) {
    var exposure by remember { mutableStateOf(0f) }
    var contrast by remember { mutableStateOf(1f) }
    var saturation by remember { mutableStateOf(1f) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCapsule(onClick = onBack) {
            Text("← Back", color = LcamGlassTokens.Dark.textPrimary)
        }
        Spacer(Modifier.height(16.dp))
        Text("Non-destructive Editor", color = LcamGlassTokens.Dark.textPrimary)
        Text("Photo: $photoId", color = LcamGlassTokens.Dark.textSecondary)

        Text("Exposure")
        Slider(value = exposure, onValueChange = { exposure = it }, valueRange = -2f..2f)
        Text("Contrast")
        Slider(value = contrast, onValueChange = { contrast = it }, valueRange = 0.5f..2f)
        Text("Saturation")
        Slider(value = saturation, onValueChange = { saturation = it }, valueRange = 0f..2f)

        Spacer(Modifier.height(24.dp))
        GlassCapsule(onClick = {
            onSave(
                EditAdjustments(
                    exposure = exposure,
                    contrast = contrast,
                    saturation = saturation
                )
            )
        }) {
            Text("Save Adjustments", color = LcamGlassTokens.Dark.textPrimary)
        }
    }
}
