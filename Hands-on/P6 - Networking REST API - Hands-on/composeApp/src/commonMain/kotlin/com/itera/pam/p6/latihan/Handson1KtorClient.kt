package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Model data yang sesuai dengan sebagian field JSON dari API
@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// Inisialisasi HttpClient dengan plugin ContentNegotiation untuk parsing JSON otomatis
val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(
            Json {
                // Mengabaikan field JSON tambahan (seperti address, phone, company) yang tidak ada di RemoteUser
                ignoreUnknownKeys = true
            }
        )
    }
}

// Melakukan GET request secara asynchronous dan mengubah body response menjadi List<RemoteUser>
suspend fun fetchUsers(): List<RemoteUser> {
    return client.get("https://jsonplaceholder.typicode.com/users").body()
}

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Text("Lengkapi TODO di Handson1KtorClient.kt, lalu lihat Solusi 1 untuk contoh pemanggilan fetchUsers() dari Composable.")
    }
}