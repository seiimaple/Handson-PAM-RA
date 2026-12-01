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
import com.itera.pam.p9.vibrate

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")

        Spacer(modifier = Modifier.height(12.dp))

        // Memanggil fungsi expect/actual vibrate() saat tombol ditekan
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Penjelasan perbedaan perilaku implementasi actual di tiap platform
        Text(
            text = "Catatan: Android & iOS akan bergetar sungguhan menggunakan hardware perangkat, sedangkan Desktop hanya mencetak log ke console.",
            color = Color.Gray
        )
    }
}