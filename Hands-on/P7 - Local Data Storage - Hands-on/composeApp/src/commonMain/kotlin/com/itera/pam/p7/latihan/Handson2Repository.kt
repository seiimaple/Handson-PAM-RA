package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.Catatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

class CatatanRepository(private val database: AppDatabase) {

    // Mengubah query SQLDelight menjadi Flow agar daftar catatan otomatis diperbarui saat tabel berubah
    fun getAll(): Flow<List<Catatan>> {
        return database.catatanQueries
            .selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)
    }

    // Menambahkan baris catatan baru ke database
    fun tambah(judul: String, isi: String) {
        database.catatanQueries.insertCatatan(judul, isi)
    }

    // Menghapus catatan dari database berdasarkan id
    fun hapus(id: Long) {
        database.catatanQueries.deleteById(id)
    }
}

@Composable
fun Handson2Screen(database: AppDatabase) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: SQLDelight Repository")
        Text("Lengkapi CatatanRepository di file ini (Handson2Repository.kt), lalu buka Latihan 3 untuk mencobanya langsung di UI.")
    }
}