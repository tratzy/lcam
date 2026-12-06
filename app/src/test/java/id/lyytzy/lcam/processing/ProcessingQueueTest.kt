package id.lyytzy.lcam.processing

import id.lyytzy.lcam.domain.model.ProcessingRequest
import id.lyytzy.lcam.domain.model.ProcessingResult
import id.lyytzy.lcam.domain.model.ProcessingStatus
import id.lyytzy.lcam.processing.pipeline.PassthroughPhotoProcessor
import id.lyytzy.lcam.processing.pipeline.PhotoProcessor
import id.lyytzy.lcam.processing.queue.ProcessingQueue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProcessingQueueTest {

    @Test
    fun passthroughCompletesWithoutClaimingEnhancement() = runTest {
        val queue = ProcessingQueue(PassthroughPhotoProcessor(), backgroundScope)
        assertNull(queue.state.value)

        queue.submit(ProcessingRequest(jobId = 1, originalUri = "content://media/1"))
        advanceUntilIdle()

        val state = queue.state.value!!
        assertEquals(ProcessingStatus.COMPLETED, state.status)
        assertFalse("Tanpa model AI, enhanced harus false", state.enhanced)
    }

    @Test
    fun failureEndsInFailedStateAndQueueKeepsWorking() = runTest {
        val flaky = object : PhotoProcessor {
            override suspend fun process(
                request: ProcessingRequest,
                report: (ProcessingStatus, Float) -> Unit,
            ): ProcessingResult {
                if (request.jobId == 1L) error("boom")
                return ProcessingResult(request.originalUri, enhanced = true)
            }
        }
        val queue = ProcessingQueue(flaky, backgroundScope)

        queue.submit(ProcessingRequest(1, "content://media/1"))
        advanceUntilIdle()
        assertEquals(ProcessingStatus.FAILED, queue.state.value!!.status)
        assertEquals("boom", queue.state.value!!.errorMessage)

        queue.submit(ProcessingRequest(2, "content://media/2"))
        advanceUntilIdle()
        assertEquals(ProcessingStatus.COMPLETED, queue.state.value!!.status)
        assertTrue(queue.state.value!!.enhanced)
    }
}
