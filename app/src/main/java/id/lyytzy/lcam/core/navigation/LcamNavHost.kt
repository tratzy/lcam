package id.lyytzy.lcam.core.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.lyytzy.lcam.core.designsystem.GlassColors
import id.lyytzy.lcam.core.designsystem.GlassNavItem
import id.lyytzy.lcam.core.designsystem.GlassNavigationBar
import id.lyytzy.lcam.feature.camera.CameraScreen
import id.lyytzy.lcam.feature.common.NotImplementedYetScreen

enum class LcamDestination(val route: String, val label: String) {
    Camera("camera", "Kamera"),
    Gallery("gallery", "Galeri"),
    AiStudio("ai_studio", "AI Studio"),
    LutLibrary("lut_library", "LUT"),
    Settings("settings", "Setelan"),
}

/** Tinggi area bar navigasi mengambang; konten layar memberi ruang sebesar ini di bawah. */
val NavBarContentPadding = 96.dp

@Composable
fun LcamNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val navigate: (LcamDestination) -> Unit = { dest ->
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(GlassColors.Background)) {
        NavHost(
            navController = navController,
            startDestination = LcamDestination.Camera.route,
            modifier = Modifier.fillMaxSize(),
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() },
            popEnterTransition = { fadeIn() },
            popExitTransition = { fadeOut() },
        ) {
            composable(LcamDestination.Camera.route) {
                CameraScreen(
                    bottomContentPadding = NavBarContentPadding,
                    onOpenGallery = { navigate(LcamDestination.Gallery) },
                )
            }
            composable(LcamDestination.Gallery.route) {
                NotImplementedYetScreen("Galeri", "Phase 6 — galeri internal, before/after, metadata.")
            }
            composable(LcamDestination.AiStudio.route) {
                NotImplementedYetScreen("AI Studio", "Phase 5 — belum ada model AI yang terpasang, jadi belum ada enhancement AI aktif.")
            }
            composable(LcamDestination.LutLibrary.route) {
                NotImplementedYetScreen("LUT Library", "Phase 4 — parser .cube dan engine LUT 3D.")
            }
            composable(LcamDestination.Settings.route) {
                NotImplementedYetScreen("Setelan", "Profil pemrosesan (FAST/BALANCED/QUALITY) dan opsi cloud menyusul.")
            }
        }

        GlassNavigationBar(
            items = LcamDestination.entries.map { GlassNavItem(it.route, it.label) },
            selectedRoute = currentRoute,
            onSelect = { item -> LcamDestination.entries.first { it.route == item.route }.let(navigate) },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
        )
    }
}
