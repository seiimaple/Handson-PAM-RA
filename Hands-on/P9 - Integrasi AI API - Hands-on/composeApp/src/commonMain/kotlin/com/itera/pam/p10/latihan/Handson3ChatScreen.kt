package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    // 1. State daftar pesan chat yang akan ditampilkan pada LazyColumn
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }

    // 2. State teks input pengguna dan status loading saat menunggu balasan AI
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hands-on 3: AI-Powered Chat UI",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 3a. Daftar bubble pesan yang mengisi sisa ruang layar dan bisa di-scroll
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                // Pesan pengguna rata kanan (End), pesan AI rata kiri (Start)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.isUser) {
                        Arrangement.End
                    } else {
                        Arrangement.Start
                    }
                ) {
                    Surface(
                        color = if (message.isUser) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = message.text,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        // 3b. Indikator loading saat menunggu respons dari AiRepository
        if (isLoading) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("AI sedang mengetik...")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 3c. Area input teks dan tombol Kirim di bagian bawah
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Tulis pesan...") },
                modifier = Modifier.weight(1f),
                enabled = !isLoading
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                enabled = !isLoading && input.isNotBlank(),
                onClick = {
                    val pertanyaan = input.trim()
                    if (pertanyaan.isEmpty()) return@Button

                    // 4a. Tambahkan pesan user ke list, kosongkan input, lalu aktifkan loading
                    messages = messages + ChatMessage(isUser = true, text = pertanyaan)
                    input = ""
                    isLoading = true

                    // 4b. Panggil AI secara asynchronous di coroutine scope
                    scope.launch {
                        try {
                            val hasil = repository.ask(pertanyaan).getOrElse {
                                "Error: ${it.message}"
                            }
                            messages = messages + ChatMessage(isUser = false, text = hasil)
                        } finally {
                            // 4c. Pastikan indikator loading dimatikan setelah selesai
                            isLoading = false
                        }
                    }
                }
            ) {
                Text("Kirim")
            }
        }
    }
}