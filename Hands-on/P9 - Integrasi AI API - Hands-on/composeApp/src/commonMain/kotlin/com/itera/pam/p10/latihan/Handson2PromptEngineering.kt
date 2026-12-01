package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Menyusun prompt lengkap dengan menyisipkan system instruction sebelum input pengguna
fun buildPrompt(userInput: String): String {
    // 1. Instruksi sistem untuk mengatur peran, gaya, dan batasan panjang jawaban AI
    val systemInstruction =
        "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia."

    // 2. Menggabungkan instruksi sistem dan pertanyaan pengguna dipisahkan baris kosong
    return """
        $systemInstruction

        Pertanyaan: ${userInput.trim()}
    """.trimIndent()
}

private val mockRepository = MockAiRepository()

@Composable
fun Handson2Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Prompt Engineering")
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Pertanyaan") }
        )
        Button(onClick = {
            // Membangun prompt final lalu mengirimkannya ke MockAiRepository
            promptPreview = buildPrompt(input)
            scope.launch {
                answer = mockRepository.ask(promptPreview).getOrElse { "Error: ${it.message}" }
            }
        }) {
            Text("Kirim (dengan System Instruction)")
        }

        Text("Prompt yang dikirim ke AI:")
        Text(promptPreview.ifBlank { "(belum dikirim)" })
        Text("Jawaban AI (mock):")
        Text(answer.ifBlank { "(belum ada jawaban)" })
    }
}