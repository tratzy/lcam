package id.lyytzy.lcam.feature.lut_library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.GlassCard
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens

@Composable
fun LutLibraryScreen(onBack: () -> Unit) {
    val categories = listOf(
        "Natural", "Emerald Green", "Cinematic", "Film",
        "Vintage", "Portrait", "Landscape", "Warm", "Cold", "Moody"
    )

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCapsule(onClick = onBack) {
            Text("← Back", color = LcamGlassTokens.Dark.textPrimary)
        }
        Spacer(Modifier.height(16.dp))
        Text("LUT Library", color = LcamGlassTokens.Dark.textPrimary)
        Text("Import .cube · Intensity · Favorites · Categories", color = LcamGlassTokens.Dark.textSecondary)

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            items(categories.size) { i ->
                GlassCard(isDark = true) {
                    Column(Modifier.padding(16.dp)) {
                        Text(categories[i], color = LcamGlassTokens.Dark.textPrimary)
                        Text("Preview", color = LcamGlassTokens.accentMint)
                    }
                }
            }
        }
    }
}
