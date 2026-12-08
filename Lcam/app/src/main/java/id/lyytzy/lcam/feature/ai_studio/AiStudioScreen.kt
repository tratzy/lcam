package id.lyytzy.lcam.feature.ai_studio

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.lyytzy.lcam.core.designsystem.GlassCard
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens

@Composable
fun AiStudioScreen(onBack: () -> Unit) {
    val features = listOf(
        "AI Auto Enhance",
        "AI Denoise",
        "AI Sharpen",
        "HDR Enhancement",
        "Detail Recovery",
        "Exposure Correction",
        "AI Upscaling (optional)"
    )

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCapsule(onClick = onBack) {
            Text("← Back", color = LcamGlassTokens.Dark.textPrimary)
        }
        Spacer(Modifier.height(16.dp))
        Text("AI Studio", color = LcamGlassTokens.Dark.textPrimary, style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text("Offline processing pipeline. Real models replace placeholders when added.", color = LcamGlassTokens.Dark.textSecondary)

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            items(features.size) { i ->
                GlassCard(isDark = true) {
                    Column(Modifier.padding(16.dp)) {
                        Text(features[i], color = LcamGlassTokens.Dark.textPrimary)
                        Text("✦", color = LcamGlassTokens.accentMint)
                    }
                }
            }
        }
    }
}
