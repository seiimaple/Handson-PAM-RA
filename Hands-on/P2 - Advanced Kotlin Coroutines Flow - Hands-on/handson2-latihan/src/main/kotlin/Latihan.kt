import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

// Flow yang mensimulasikan sensor suhu dengan mengirim 10 data acak (20-39°C) tiap 500ms
fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40) // Random 20-39°C
        emit(temp)
    }
}

fun main() = runBlocking {
    temperatureSensor()
        // 1. Menyaring hanya suhu di atas 30°C
        .filter { temp -> temp > 30 }
        // 2. Mengubah nilai suhu (Int) menjadi teks peringatan (String)
        .map { temp -> "⚠️ WARNING: Suhu tinggi terdeteksi: ${temp}°C" }
        // 3. Menerima dan menampilkan setiap data yang lolos filter
        .collect { warning ->
            println(warning)
        }
}