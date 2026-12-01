package com.itera.pam.p1.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

@Composable
fun Handson3Screen() {
    // Membungkus konten dalam Card selebar layar dengan jarak luar (margin) 16dp
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Menyusun elemen profil secara vertikal dengan jarak dalam (padding) 16dp
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Nama: Rifka Priseilla Br Silitonga")
            Text("NIM: 123140024")

            // Menyusun label dan nama platform secara horizontal dalam satu baris
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}