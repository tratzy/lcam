package id.lyytzy.lcam.feature.camera

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import id.lyytzy.lcam.core.designsystem.GlassCapsule
import id.lyytzy.lcam.core.designsystem.GlassShutterButton
import id.lyytzy.lcam.core.designsystem.LcamGlassTokens
import id.lyytzy.lcam.processing.pipeline.ProcessingStatus
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@Composable
fun CameraScreen(
    onOpenGallery: () -> Unit,
    onOpenAiStudio: () -> Unit,
    onOpenLut: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted -> hasCameraPermission = granted }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    var imageCapture by remember { mutableStateOf<ImageCapture?>(null) }
    var cameraSelector by remember { mutableStateOf(CameraSelector.DEFAULT_BACK_CAMERA) }
    var processingStatus by remember { mutableStateOf<ProcessingStatus?>(null) }
    var showGrid by remember { mutableStateOf(false) }
    var flashEnabled by remember { mutableStateOf(false) }
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }

    DisposableEffect(Unit) {
        onDispose { cameraExecutor.shutdown() }
    }

    if (!hasCameraPermission) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Camera permission required", color = LcamGlassTokens.Dark.textPrimary)
        }
        return
    }

    Box(Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                val previewView = PreviewView(ctx)
                val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()
                    val preview = Preview.Builder().build().also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }
                    imageCapture = ImageCapture.Builder()
                        .setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY)
                        .build()

                    try {
                        cameraProvider.unbindAll()
                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            cameraSelector,
                            preview,
                            imageCapture
                        )
                    } catch (e: Exception) {
                        Log.e("CameraScreen", "Binding failed", e)
                    }
                }, ContextCompat.getMainExecutor(ctx))
                previewView
            },
            modifier = Modifier.fillMaxSize(),
            update = { /* selector changes handled via recompose if needed */ }
        )

        if (showGrid) {
            GridOverlay()
        }

        // Top floating controls
        Row(
            Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(top = 48.dp, start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            GlassCapsule(isDark = true) {
                Text("Lcam", color = LcamGlassTokens.Dark.textPrimary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GlassCapsule(isDark = true, onClick = { showGrid = !showGrid }) {
                    Text(if (showGrid) "Grid On" else "Grid", color = LcamGlassTokens.Dark.textPrimary)
                }
                GlassCapsule(isDark = true, onClick = { flashEnabled = !flashEnabled }) {
                    Text(if (flashEnabled) "Flash On" else "Flash", color = LcamGlassTokens.Dark.textPrimary)
                }
                GlassCapsule(isDark = true, onClick = onOpenLut) {
                    Text("LUT", color = LcamGlassTokens.Dark.textPrimary)
                }
                GlassCapsule(isDark = true, onClick = onOpenSettings) {
                    Text("⚙", color = LcamGlassTokens.Dark.textPrimary)
                }
            }
        }

        // Bottom controls
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            processingStatus?.let {
                Text(it.name, color = LcamGlassTokens.accentMint)
                Spacer(Modifier.height(12.dp))
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                GlassCapsule(isDark = true, onClick = onOpenGallery) {
                    Text("Gallery", color = LcamGlassTokens.Dark.textPrimary)
                }

                GlassShutterButton(
                    onCapture = {
                        takePhoto(
                            context = context,
                            imageCapture = imageCapture,
                            executor = cameraExecutor,
                            onStatus = { processingStatus = it }
                        )
                    }
                )

                GlassCapsule(isDark = true, onClick = {
                    cameraSelector = if (cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA)
                        CameraSelector.DEFAULT_FRONT_CAMERA
                    else
                        CameraSelector.DEFAULT_BACK_CAMERA
                }) {
                    Text("↻", color = LcamGlassTokens.Dark.textPrimary)
                }
            }
        }
    }
}

private fun takePhoto(
    context: Context,
    imageCapture: ImageCapture?,
    executor: ExecutorService,
    onStatus: (ProcessingStatus) -> Unit
) {
    val capture = imageCapture ?: return
    onStatus(ProcessingStatus.CAPTURING)

    val name = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(System.currentTimeMillis())
    val photoFile = File(context.filesDir, "LCAM_$name.jpg")

    val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

    capture.takePicture(
        outputOptions,
        executor,
        object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                onStatus(ProcessingStatus.ANALYZING)
                Log.d("CameraScreen", "Original photo saved: ${photoFile.absolutePath}")
                // Phase 3+: enqueue to ImageProcessingPipeline
                onStatus(ProcessingStatus.COMPLETED)
            }

            override fun onError(exc: ImageCaptureException) {
                Log.e("CameraScreen", "Capture failed", exc)
                onStatus(ProcessingStatus.FAILED)
            }
        }
    )
}
