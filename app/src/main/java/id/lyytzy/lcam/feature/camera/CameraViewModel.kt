package id.lyytzy.lcam.feature.camera

import android.app.Application
import android.net.Uri
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.lifecycle.AndroidViewModel
import id.lyytzy.lcam.LcamApplication
import id.lyytzy.lcam.domain.model.ProcessingRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CameraUiState(
    val lensFacing: Int = CameraSelector.LENS_FACING_BACK,
    val flashMode: Int = ImageCapture.FLASH_MODE_OFF,
    val zoomRatio: Float = 1f,
    val isCapturing: Boolean = false,
    val lastSavedUri: Uri? = null,
    val errorMessage: String? = null,
)

class CameraViewModel(application: Application) : AndroidViewModel(application) {

    private val container = (application as LcamApplication).container
    val engine = container.cameraEngine
    val capabilities = engine.capabilities
    val processing = container.processingQueue.state

    private val _ui = MutableStateFlow(CameraUiState())
    val ui: StateFlow<CameraUiState> = _ui.asStateFlow()

    private var nextJobId = System.currentTimeMillis()

    fun toggleLens() {
        _ui.update {
            it.copy(
                lensFacing = if (it.lensFacing == CameraSelector.LENS_FACING_BACK) {
                    CameraSelector.LENS_FACING_FRONT
                } else {
                    CameraSelector.LENS_FACING_BACK
                },
                zoomRatio = 1f,
            )
        }
    }

    fun cycleFlash() {
        val next = when (_ui.value.flashMode) {
            ImageCapture.FLASH_MODE_OFF -> ImageCapture.FLASH_MODE_AUTO
            ImageCapture.FLASH_MODE_AUTO -> ImageCapture.FLASH_MODE_ON
            else -> ImageCapture.FLASH_MODE_OFF
        }
        _ui.update { it.copy(flashMode = next) }
        engine.setFlashMode(next)
    }

    fun setZoom(ratio: Float) {
        _ui.update { it.copy(zoomRatio = ratio) }
        engine.setZoomRatio(ratio)
    }

    fun onCameraError(t: Throwable) {
        _ui.update { it.copy(errorMessage = t.message ?: "Kamera gagal dibuka") }
    }

    fun dismissError() {
        _ui.update { it.copy(errorMessage = null) }
    }

    fun capture() {
        if (_ui.value.isCapturing) return
        _ui.update { it.copy(isCapturing = true, errorMessage = null) }
        engine.takePicture { result ->
            result.onSuccess { uri ->
                _ui.update { it.copy(isCapturing = false, lastSavedUri = uri) }
                container.processingQueue.submit(
                    ProcessingRequest(jobId = nextJobId++, originalUri = uri.toString()),
                )
            }.onFailure { e ->
                _ui.update {
                    it.copy(isCapturing = false, errorMessage = e.message ?: "Gagal mengambil foto")
                }
            }
        }
    }
}
