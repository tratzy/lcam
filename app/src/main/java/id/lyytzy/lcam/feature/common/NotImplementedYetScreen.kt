package id.lyytzy.lcam.feature.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.lyytzy.lcam.core.designsystem.GlassCard
import id.lyytzy.lcam.core.designsystem.GlassColors

/** Layar jujur untuk fitur yang dijadwalkan di fase berikutnya: tidak berpura-pura berfungsi. */
@Composable
fun NotImplementedYetScreen(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize().statusBarsPadding().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        GlassCard {
            Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(title, color = GlassColors.TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                Text("Belum diimplementasikan", color = GlassColors.Accent, fontSize = 13.sp)
                Text(description, color = GlassColors.TextSecondary, fontSize = 14.sp)
            }
        }
    }
}
