package id.lyytzy.lcam.feature.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.GlassSlider
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var profile by remember { mutableStateOf("BALANCED") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCapsule(onClick = onBack) {
            Text("← Back", color = LcamGlassTokens.Dark.textPrimary)
        }
        Spacer(Modifier.height(16.dp))
        Text("Settings", color = LcamGlassTokens.Dark.textPrimary)
        Text("Processing Profile", color = LcamGlassTokens.Dark.textSecondary)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 12.dp)) {
            listOf("FAST", "BALANCED", "QUALITY").forEach { p ->
                GlassCapsule(onClick = { profile = p }) {
                    Text(p, color = if (profile == p) LcamGlassTokens.accentMint else LcamGlassTokens.Dark.textPrimary)
                }
            }
        }

        Text("Current: $profile", color = LcamGlassTokens.Dark.textPrimary)
        Spacer(Modifier.height(24.dp))
        Text("Cloud AI (optional) — disabled by default. Requires explicit user consent before any upload.", color = LcamGlassTokens.Dark.textSecondary)
    }
}
