package id.lyytzy.lcam.processing.pipeline

import id.lyytzy.lcam.domain.model.ProcessingRequest
import id.lyytzy.lcam.domain.model.ProcessingResult
import id.lyytzy.lcam.domain.model.ProcessingStatus

/**
 * Kontrak pipeline pemrosesan foto. Implementasi nyata (analisis, denoise, enhance, LUT, export)
 * ditambahkan di Phase 3-5. Implementasi harus kooperatif terhadap pembatalan coroutine.
 */
interface PhotoProcessor {
    suspend fun process(
        request: ProcessingRequest,
        report: (ProcessingStatus, Float) -> Unit,
    ): ProcessingResult
}

/**
 * Processor sementara: TIDAK melakukan enhancement AI. Foto original tetap utuh dan dikembalikan
 * apa adanya dengan enhanced = false. Berfungsi juga sebagai fallback "hasil original".
 */
class PassthroughPhotoProcessor : PhotoProcessor {
    override suspend fun process(
        request: ProcessingRequest,
        report: (ProcessingStatus, Float) -> Unit,
    ): ProcessingResult {
        report(ProcessingStatus.COMPLETED, 1f)
        return ProcessingResult(outputUri = request.originalUri, enhanced = false)
    }
}
