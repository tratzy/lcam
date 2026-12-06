package id.lyytzy.lcam.feature.camera

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageCapture
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import id.lyytzy.lcam.core.designsystem.GlassButton
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.GlassColors
import id.lyytzy.lcam.core.designsystem.GlassShutterButton
import id.lyytzy.lcam.domain.model.ProcessingStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun CameraScreen(
    bottomContentPadding: androidx.compose.ui.unit.Dp,
    onOpenGallery: () -> Unit,
    viewModel: CameraViewModel = viewModel(),
) {
    val context = LocalContext.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED,
        )
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        hasPermission = it
    }
    LaunchedEffect(Unit) {
        if (!hasPermission) launcher.launch(Manifest.permission.CAMERA)
    }

    if (!hasPermission) {
        PermissionRationale(onRequest = { launcher.launch(Manifest.permission.CAMERA) })
        return
    }

    val ui by viewModel.ui.collectAsStateWithLifecycle()
    val caps by viewModel.capabilities.collectAsStateWithLifecycle()
    val processing by viewModel.processing.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val previewView = remember {
        PreviewView(context).apply { scaleType = PreviewView.ScaleType.FILL_CENTER }
    }

    // Rebind hanya saat lensa berganti (flash & zoom diatur tanpa rebind).
    LaunchedEffect(ui.lensFacing) {
        viewModel.engine.bind(
            owner = lifecycleOwner,
            previewView = previewView,
            lensFacing = ui.lensFacing,
            flashMode = ui.flashMode,
            onError = viewModel::onCameraError,
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { previewView },
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        viewModel.engine.focusAt(previewView, offset.x, offset.y)
                    }
                },
        )

        // Kontrol atas
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (caps.hasFlash) {
                GlassButton(text = flashLabel(ui.flashMode), onClick = viewModel::cycleFlash)
            } else {
                GlassCapsule { Text("Tanpa flash", color = GlassColors.TextSecondary, fontSize = 13.sp) }
            }
            ProcessingChip(processing?.status, processing?.errorMessage)
        }

        // Kontrol bawah
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = bottomContentPadding + 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            ZoomSelector(
                minZoom = caps.minZoomRatio,
                maxZoom = caps.maxZoomRatio,
                current = ui.zoomRatio,
                onSelect = viewModel::setZoom,
            )

            ui.errorMessage?.let { msg ->
                GlassCapsule(onClick = viewModel::dismissError) {
                    Text(msg, color = GlassColors.Error, fontSize = 13.sp, textAlign = TextAlign.Center)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LastPhotoThumbnail(uri = ui.lastSavedUri, onClick = onOpenGallery)
                GlassShutterButton(onClick = viewModel::capture, isBusy = ui.isCapturing)
                GlassButton(text = "Balik", onClick = viewModel::toggleLens)
            }
        }
    }
}

private fun flashLabel(mode: Int): String = when (mode) {
    ImageCapture.FLASH_MODE_AUTO -> "Flash: Auto"
    ImageCapture.FLASH_MODE_ON -> "Flash: On"
    else -> "Flash: Off"
}

@Composable
private fun ProcessingChip(status: ProcessingStatus?, error: String?) {
    val text = when (status) {
        null -> return
        ProcessingStatus.COMPLETED -> "Tersimpan"
        ProcessingStatus.FAILED -> "Gagal: ${error ?: "tidak diketahui"} (original aman)"
        else -> "Memproses: ${status.name.lowercase().replace('_', ' ')}"
    }
    GlassCapsule {
        Text(text, color = GlassColors.TextPrimary, fontSize = 12.sp)
    }
}

@Composable
private fun ZoomSelector(
    minZoom: Float,
    maxZoom: Float,
    current: Float,
    onSelect: (Float) -> Unit,
) {
    val presets = listOf(0.5f, 1f, 2f, 5f).filter { it >= minZoom - 0.01f && it <= maxZoom + 0.01f }
    if (presets.size < 2) return
    GlassCapsule(contentPadding = androidx.compose.foundation.layout.PaddingValues(6.dp)) {
        presets.forEach { z ->
            val selected = kotlin.math.abs(current - z) < 0.05f
            GlassButton(
                text = if (z < 1f) "${z}x" else "${z.toInt()}x",
                onClick = { onSelect(z) },
                selected = selected,
            )
        }
    }
}

@Composable
private fun LastPhotoThumbnail(uri: Uri?, onClick: () -> Unit) {
    val context = LocalContext.current
    val bitmap by produceState<Bitmap?>(initialValue = null, key1 = uri) {
        value = if (uri == null) {
            null
        } else {
            withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(
                            stream,
                            null,
                            BitmapFactory.Options().apply { inSampleSize = 8 },
                        )
                    }
                }.getOrNull()
            }
        }
    }
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .background(GlassColors.Fill)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        bitmap?.let {
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Foto terakhir",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun PermissionRationale(onRequest: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            "Lcam memerlukan izin kamera untuk mengambil foto.",
            color = GlassColors.TextPrimary,
            textAlign = TextAlign.Center,
        )
        Box(modifier = Modifier.padding(top = 16.dp)) {
            GlassButton(text = "Berikan izin", onClick = onRequest)
        }
    }
}
