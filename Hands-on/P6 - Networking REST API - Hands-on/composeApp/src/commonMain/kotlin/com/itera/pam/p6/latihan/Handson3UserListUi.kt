package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {
    // 1. Membuat dan mengingat instance state holder agar tidak dibuat ulang saat recomposition
    val holder = remember { UserListStateHolder() }

    // 2. Mengamati perubahan StateFlow sebagai Compose State
    val state by holder.state.collectAsState()

    // 3. Memanggil load() satu kali saat screen pertama kali ditampilkan
    LaunchedEffect(Unit) {
        holder.load()
    }

    // 4. Membuat coroutine scope untuk menjalankan fungsi suspend dari event klik (tombol retry)
    val scope = rememberCoroutineScope()

    // 5. Menampilkan UI sesuai status UiState saat ini
    // Menggunakan variabel lokal `currentState` agar smart cast Kotlin berjalan aman
    when (val currentState = state) {
        is UiState.Loading -> {
            // Menampilkan indikator loading di tengah layar
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success -> {
            // Menampilkan daftar user secara efisien dengan LazyColumn
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(currentState.users, key = { it.id }) { user ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = user.name,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = user.email,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }

        is UiState.Error -> {
            // Menampilkan pesan error dan tombol untuk memuat ulang data
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Gagal memuat data: ${currentState.message}",
                    color = Color.Red
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}