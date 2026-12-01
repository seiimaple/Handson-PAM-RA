import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class CounterManager {
    // State internal yang bisa diubah (mutable) dengan nilai awal 0
    private val _count = MutableStateFlow(0)

    // State publik yang hanya bisa dibaca (read-only) oleh UI/observer
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        // Menambah nilai state sebesar 1
        _count.value++
    }

    fun decrement() {
        // Mengurangi nilai state hanya jika lebih dari 0 agar tidak negatif
        if (_count.value > 0) {
            _count.value--
        }
    }

    fun reset() {
        // Mengembalikan nilai state ke 0
        _count.value = 0
    }
}

fun main() = runBlocking {
    val counter = CounterManager()

    // Mengamati perubahan nilai count secara real-time di background
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }

    delay(100)
    counter.increment() // Count: 1
    delay(100)
    counter.increment() // Count: 2
    delay(100)
    counter.decrement() // Count: 1
    delay(100)
    counter.reset()     // Count: 0
    delay(100)

    // Menghentikan proses collect agar program bisa selesai
    job.cancel()
}