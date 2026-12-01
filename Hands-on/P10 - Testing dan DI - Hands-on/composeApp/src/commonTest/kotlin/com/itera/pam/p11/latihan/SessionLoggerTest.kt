package com.itera.pam.p11.latihan

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// 1. Mendelegasikan seluruh kontrak TimeSource (termasuk markNow()) langsung ke `source`
class FakeClockProvider(
    val source: TestTimeSource = TestTimeSource()
) : ClockProvider, TimeSource by source

class SessionLoggerTest {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // Arrange: siapkan FakeClockProvider dan suntikkan ke SessionLogger
        val fakeClock = FakeClockProvider()
        val logger = SessionLogger(fakeClock)

        // Act: mulai sesi, majukan jam palsu tepat 5 detik, lalu akhiri sesi
        logger.startSession()
        fakeClock.source += 5.seconds
        val elapsed = logger.endSession()

        // Assert: pastikan durasi yang tercatat persis 5 detik (deterministik)
        assertEquals(5.seconds, elapsed)
    }
}