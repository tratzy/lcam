package id.lyytzy.lcam.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.lyytzy.lcam.feature.camera.CameraScreen
import id.lyytzy.lcam.feature.editor.EditorScreen
import id.lyytzy.lcam.feature.gallery.GalleryScreen
import id.lyytzy.lcam.feature.ai_studio.AiStudioScreen
import id.lyytzy.lcam.feature.lut_library.LutLibraryScreen
import id.lyytzy.lcam.feature.settings.SettingsScreen

sealed class Screen(val route: String) {
    object Camera : Screen("camera")
    object Gallery : Screen("gallery")
    object AiStudio : Screen("ai_studio")
    object LutLibrary : Screen("lut_library")
    object Settings : Screen("settings")
    object Editor : Screen("editor/{photoId}") {
        fun createRoute(photoId: String) = "editor/$photoId"
    }
}

@Composable
fun LcamNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Camera.route
    ) {
        composable(Screen.Camera.route) {
            CameraScreen(
                onOpenGallery = { navController.navigate(Screen.Gallery.route) },
                onOpenAiStudio = { navController.navigate(Screen.AiStudio.route) },
                onOpenLut = { navController.navigate(Screen.LutLibrary.route) },
                onOpenSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AiStudio.route) {
            AiStudioScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LutLibrary.route) {
            LutLibraryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Editor.route) { backStack ->
            val photoId = backStack.arguments?.getString("photoId") ?: ""
            EditorScreen(
                photoId = photoId,
                onBack = { navController.popBackStack() },
                onSave = { /* persist to EditHistoryEntity */ }
            )
        }
    }
}
