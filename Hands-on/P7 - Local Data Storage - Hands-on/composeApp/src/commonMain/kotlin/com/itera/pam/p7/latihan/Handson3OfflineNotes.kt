package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {
    // 1. Membuat dan mengingat instance CatatanRepository dari database
    val repository = remember(database) { CatatanRepository(database) }

    // 2. Mengamati Flow daftar catatan secara real-time sebagai Compose State
    val catatanList by repository.getAll().collectAsState(initial = emptyList())

    // State lokal untuk menampung input form judul dan isi catatan
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hands-on 3: Catatan Offline-First",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 4. Form input untuk menambahkan catatan baru ke database lokal
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (judul.isNotBlank()) {
                    // Simpan ke SQLDelight lalu kosongkan kembali form input
                    repository.tambah(judul.trim(), isi.trim())
                    judul = ""
                    isi = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Menampilkan daftar catatan dari database lokal menggunakan LazyColumn
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(catatanList, key = { it.id }) { catatan ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 8.dp)
                        ) {
                            Text(
                                text = catatan.judul,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = catatan.isi,
                                color = Color.Gray
                            )
                        }

                        // Menghapus catatan berdasarkan id di database
                        Button(onClick = { repository.hapus(catatan.id) }) {
                            Text("Hapus")
                        }
                    }
                }
            }
        }
    }
}