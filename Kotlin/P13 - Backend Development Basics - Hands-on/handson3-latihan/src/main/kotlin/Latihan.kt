import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

// Hands-on 3: Request Handling & Status Code

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/echo") { exchange ->
        if (exchange.requestMethod != "POST") {
            // TODO 1: Kirim 405 Method Not Allowed (tanpa body), lalu keluar dari handler
            exchange.sendResponseHeaders(405, -1)
            exchange.close()
            return@createContext
        }

        // TODO 2: Baca seluruh isi request body menjadi ByteArray
        val requestBytes: ByteArray = exchange.requestBody.readBytes()

        // TODO 3: Kirim balik requestBytes sebagai response body dengan status 200
        exchange.sendResponseHeaders(200, requestBytes.size.toLong())
        exchange.responseBody.use { it.write(requestBytes) }
    }

    server.createContext("/") { exchange ->
        // TODO 4: Handler default, kirim 404 dengan body "Not Found: <path>"
        val path = exchange.requestURI.path
        val body = "Not Found: $path".toByteArray()
        exchange.sendResponseHeaders(404, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }

    server.start()
    println("Server berjalan di http://localhost:8080")
    println("Coba: curl -X POST -d 'halo dunia' http://localhost:8080/echo")
    println("Coba: curl -i http://localhost:8080/tidak-ada")

    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}