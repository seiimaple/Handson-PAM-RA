import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

// Hands-on 1: HTTP Server Sederhana

fun main() {
    // TODO 1: Buat HttpServer yang listen di 0.0.0.0 port 8080
    //         -> InetSocketAddress("0.0.0.0", 8080); angka 0 = ukuran antrean default
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    // TODO 2: Daftarkan context "/hello" beserta handler-nya
    server.createContext("/hello") { exchange ->
        // siapkan body response dalam bytes
        val body = "Hello, Kotlin Backend!".toByteArray()

        // kirim header: status 200 OK dan panjang body
        exchange.sendResponseHeaders(200, body.size.toLong())

        // tulis body ke stream response, lalu tutup stream-nya
        exchange.responseBody.use { it.write(body) }
    }

    // TODO 3: Jalankan server, lalu print pesan
    server.start()
    println("Server berjalan di port 8080")

    // Berhenti otomatis setelah 10 detik
    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}