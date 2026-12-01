package com.itera.pam.p11.latihan

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

class CounterTest {

    @Test
    fun incrementMenambahNilaiCounter() {
        // Arrange: siapkan instance Counter baru (nilai awal 0)
        val counter = Counter()

        // Act: panggil increment() sebanyak dua kali
        counter.increment()
        counter.increment()

        // Assert: pastikan nilai akhir counter adalah 2
        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakBolehMembuatNilaiDiBawahNol() {
        // Arrange: siapkan instance Counter baru (nilai awal 0)
        val counter = Counter()

        // Act: coba kurangi nilai saat masih 0
        counter.decrement()

        // Assert: pastikan nilai tetap bertahan di batas bawah 0 (tidak menjadi -1)
        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        // Arrange: siapkan Counter lalu naikkan nilainya menjadi 3
        val counter = Counter()
        counter.increment()
        counter.increment()
        counter.increment()

        // Act: panggil reset() untuk mengosongkan hitungan
        counter.reset()

        // Assert: pastikan nilai kembali ke 0
        assertEquals(0, counter.value.value)
    }
}