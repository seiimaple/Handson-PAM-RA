package com.itera.pam.p11.latihan

import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertNotNull

class KoinModuleTest : KoinTest {

    // 1. Deklarasi dependency secara lazy menggunakan delegate by inject() dari KoinTest
    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        // 2. Memulai Koin container dan memuat appModule sebelum setiap test dijalankan
        startKoin {
            modules(appModule)
        }
    }

    @AfterTest
    fun tearDown() {
        // Menghentikan Koin container setelah test selesai agar tidak bentrok dengan test lain
        stopKoin()
    }

    @Test
    fun semuaDependencyDiAppModuleBerhasilDiResolve() {
        // 3. Mengakses kedua property untuk memicu resolusi dari Koin dan memastikan tidak null
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }
}