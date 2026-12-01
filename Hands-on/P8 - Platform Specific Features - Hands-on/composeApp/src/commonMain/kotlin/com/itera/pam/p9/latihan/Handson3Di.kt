package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.di.GreetingRepository
import org.koin.compose.koinInject

@Composable
fun Handson3Screen() {
    // Mengambil instance GreetingRepository yang sudah disediakan oleh modul Koin
    val repository = koinInject<GreetingRepository>()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Dependency Injection dengan Koin")

        Spacer(modifier = Modifier.height(8.dp))

        // Menampilkan pesan yang diambil dari dependency GreetingRepository
        Text(repository.greeting())
    }
}