import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

// Hands-on 2: Routing & JSON Sederhana

data class User(val id: Int, val name: String)

val users = listOf(
    User(1, "Andi"),
    User(2, "Budi"),
    User(3, "Citra")
)

// TODO 1: Ubah List<User> menjadi string JSON array
fun usersToJson(users: List<User>): String {
    return users.joinToString(prefix = "[", postfix = "]", separator = ",") { user ->
        """{"id":${user.id},"name":"${user.name}"}"""
    }
}

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/users") { exchange ->
        // TODO 2: Panggil usersToJson(users), jadikan bytes untuk response body
        val body = usersToJson(users).toByteArray()

        // TODO 3: Set header Content-Type SEBELUM sendResponseHeaders
        exchange.responseHeaders.set("Content-Type", "application/json")

        // TODO 4: Kirim status 200, tulis body, tutup stream
        exchange.sendResponseHeaders(200, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }

    server.start()
    println("Server berjalan di http://localhost:8080 — coba: curl http://localhost:8080/users")

    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}