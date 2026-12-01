package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1Screen() {
    // Deklarasi state counter dengan nilai awal 0 yang bertahan saat recomposition
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Latihan 1: Counter App dengan State")

        Spacer(modifier = Modifier.height(12.dp))

        // Menampilkan nilai count saat ini
        Text("Count: $count")

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Tombol decrement: otomatis nonaktif (disabled) saat count bernilai 0
            Button(
                onClick = { if (count > 0) count-- },
                enabled = count > 0
            ) {
                Text("-")
            }

            // Tombol increment untuk menambah count sebesar 1
            Button(onClick = { count++ }) {
                Text("+")
            }

            // Tombol reset untuk mengembalikan count ke 0
            Button(onClick = { count = 0 }) {
                Text("Reset")
            }
        }
    }
}