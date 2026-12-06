package id.lyytzy.lcam.processing.queue

import id.lyytzy.lcam.domain.model.ProcessingRequest
import id.lyytzy.lcam.domain.model.ProcessingState
import id.lyytzy.lcam.domain.model.ProcessingStatus
import id.lyytzy.lcam.processing.pipeline.PhotoProcessor
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Antrian serial: hanya satu foto diproses pada satu waktu agar penggunaan RAM terkendali.
 * Foto original sudah tersimpan di MediaStore sebelum masuk antrian, sehingga kegagalan
 * tidak pernah menghilangkan foto (fallback = original).
 * Persistensi lintas proses (WorkManager) ditambahkan di Phase 3.
 */
class ProcessingQueue(
    private val processor: PhotoProcessor,
    scope: CoroutineScope,
) {
    private val channel = Channel<ProcessingRequest>(Channel.UNLIMITED)
    private val _state = MutableStateFlow<ProcessingState?>(null)
    val state: StateFlow<ProcessingState?> = _state.asStateFlow()

    init {
        scope.launch {
            for (request in channel) {
                run(request)
            }
        }
    }

    fun submit(request: ProcessingRequest) {
        _state.value = ProcessingState(request.jobId, request.originalUri, ProcessingStatus.ANALYZING)
        channel.trySend(request)
    }

    private suspend fun run(request: ProcessingRequest) {
        try {
            val result = processor.process(request) { status, progress ->
                _state.value = ProcessingState(request.jobId, request.originalUri, status, progress)
            }
            _state.value = ProcessingState(
                jobId = request.jobId,
                originalUri = request.originalUri,
                status = ProcessingStatus.COMPLETED,
                progress = 1f,
                enhanced = result.enhanced,
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _state.value = ProcessingState(
                jobId = request.jobId,
                originalUri = request.originalUri,
                status = ProcessingStatus.FAILED,
                errorMessage = e.message ?: "Pemrosesan gagal",
            )
        }
    }
}
