package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {
    // Memanggil fungsi expect/actual untuk mengecek status izin kamera saat ini
    val granted = hasCameraPermission()

    // Menentukan teks status dan pesan sesuai hasil pengecekan (true/false)
    val statusText = if (granted) "Diizinkan" else "Belum Diizinkan"
    val pesan = if (granted) {
        "Kamera siap digunakan pada perangkat ini."
    } else {
        "Izin kamera belum diberikan. Aktifkan izin kamera untuk menggunakan fitur ini."
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")

        Spacer(modifier = Modifier.height(8.dp))

        // Menampilkan status izin dengan warna pembeda (hijau jika diizinkan, merah jika belum)
        Text(
            text = "Status izin kamera: $statusText",
            color = if (granted) Color(0xFF2E7D32) else Color.Red
        )

        // Menampilkan pesan detail sesuai kondisi boolean
        Text(
            text = pesan,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { /* simulasi tombol minta izin, di luar cakupan hands-on ini */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}