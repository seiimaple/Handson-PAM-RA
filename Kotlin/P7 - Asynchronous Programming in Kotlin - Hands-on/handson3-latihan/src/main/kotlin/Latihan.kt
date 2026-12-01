import kotlinx.coroutines.*

// Hands-on 3: Structured Concurrency & Cancellation
// Tugas: Implementasikan DownloadManager yang men-download beberapa "file"
// (disimulasikan dengan delay) sebagai child coroutine dari satu Job. Jika
// Job tersebut dibatalkan (cancel), SEMUA child coroutine yang belum
// selesai harus ikut berhenti (ini yang disebut structured concurrency).
//
// CATATAN: File ini SENGAJA belum bisa di-compile sampai kamu melengkapi
// semua TODO di bawah — itu normal untuk latihan ini!

class DownloadManager(private val scope: CoroutineScope) {

    fun downloadFile(name: String, durationMs: Long): Job {
        // TODO 1: Gunakan scope.launch untuk membuat child coroutine baru.
        return scope.launch {
            delay(durationMs)
            println("$name selesai di-download")
        }
    }
}

fun main() = runBlocking {
    // TODO 2: Buat sebuah Job induk (parent) baru dengan Job()
    val parentJob = Job()

    // TODO 3: Buat CoroutineScope baru dari parentJob tersebut
    val scope = CoroutineScope(parentJob)

    val manager = DownloadManager(scope)

    manager.downloadFile("foto.jpg", 1000)
    manager.downloadFile("video.mp4", 3000)
    manager.downloadFile("dokumen.pdf", 1500)

    // Beri waktu foto.jpg (1000ms) selesai, tapi hentikan sebelum dokumen.pdf (1500ms) selesai
    delay(1200)

    println("Membatalkan sisa download...")
    // TODO 4: Batalkan parentJob dengan cancel()
    parentJob.cancel()

    delay(2000) // Tunggu untuk membuktikan video.mp4 dan dokumen.pdf memang tidak selesai
    println("Selesai.")
}
