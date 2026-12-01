package com.itera.pam.p1.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

// Fungsi untuk membuat pesan sapaan sesuai platform yang sedang berjalan
fun getGreetingMessage(): String {
    // Memanggil fungsi expect/actual untuk mengambil nama platform saat ini (Android/iOS/Desktop)
    val platform = getPlatformName()

    // Mengembalikan teks sapaan menggunakan string template
    return "Halo dari $platform!"
}

@Composable
fun Handson1Screen() {
    // Menampilkan judul dan hasil pesan sapaan secara vertikal dengan padding 16dp
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Expect/Actual")
        Text(getGreetingMessage())
    }
}