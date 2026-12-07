package id.lyytzy.lcam.feature.gallery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens

@Composable
fun GalleryScreen(
    onBack: () -> Unit,
    onOpenEditor: (String) -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        GlassCapsule(isDark = false, onClick = onBack) {
            Text("← Back", color = LcamGlassTokens.Light.textPrimary)
        }
        Spacer(Modifier.height(16.dp))
        Text("Lcam Gallery", color = LcamGlassTokens.Light.textPrimary)
        Text("Original + Enhanced photos (MediaStore + Room metadata)")

        // Placeholder list – will be replaced with Flow from PhotoDao
        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(3) { index ->
                Text(
                    "Photo $index — tap to edit",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable { onOpenEditor("photo_$index") },
                    color = LcamGlassTokens.Light.textPrimary
                )
            }
        }
    }
}
