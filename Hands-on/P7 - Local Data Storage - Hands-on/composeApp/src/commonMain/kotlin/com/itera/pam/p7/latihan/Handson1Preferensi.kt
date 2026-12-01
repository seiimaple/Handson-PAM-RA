package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

private const val KEY_JUMLAH_DIBUKA = "jumlah_dibuka"

@Composable
fun Handson1Screen(database: AppDatabase) {
    // State untuk menampilkan jumlah pembukaan aplikasi di UI
    var jumlah by remember { mutableStateOf(0L) }

    // Dijalankan sekali setiap kali layar ini dibuka (read-modify-write)
    LaunchedEffect(Unit) {
        // 1. Membaca nilai lama dari tabel Preferensi (default 0L jika belum ada)
        val nilaiLama = database.preferensiQueries
            .selectByKey(KEY_JUMLAH_DIBUKA)
            .executeAsOneOrNull()
            ?.prefValue
            ?.toLongOrNull() ?: 0L

        // 2. Menghitung nilai baru dengan menambah 1
        val nilaiBaru = nilaiLama + 1

        // 3. Menyimpan kembali nilai baru ke database agar persisten lintas restart
        database.preferensiQueries.upsert(KEY_JUMLAH_DIBUKA, nilaiBaru.toString())

        // 4. Memperbarui state agar UI menampilkan nilai terbaru
        jumlah = nilaiBaru
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Preferensi Sederhana")
        Text("Aplikasi ini sudah dibuka: $jumlah kali")
    }
}