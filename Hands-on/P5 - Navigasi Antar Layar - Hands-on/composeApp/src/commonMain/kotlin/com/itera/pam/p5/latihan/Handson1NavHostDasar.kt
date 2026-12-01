package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Handson1Screen() {
    // Membuat dan mengingat NavController untuk mengelola perpindahan layar dan back stack
    val navController = rememberNavController()

    // Wadah graf navigasi dengan rute awal "home"
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Mendaftarkan rute "home" ke HomeScreen
        composable("home") {
            HomeScreen(navController)
        }

        // Mendaftarkan rute "detail" ke DetailScreen
        composable("detail") {
            DetailScreen(navController)
        }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            // Berpindah ke rute "detail" (menambahkan layar baru ke back stack)
            navController.navigate("detail")
        }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            // Mengeluarkan layar saat ini dari back stack untuk kembali ke layar sebelumnya
            navController.popBackStack()
        }) {
            Text("< Kembali")
        }
    }
}