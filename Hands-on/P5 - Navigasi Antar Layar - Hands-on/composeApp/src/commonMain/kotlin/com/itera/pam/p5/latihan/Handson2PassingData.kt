package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Arrangement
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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    // Mendefinisikan NavHost dengan layar awal "home"
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Rute daftar item (Home)
        composable("home") {
            HomeListScreen(navController)
        }

        // Rute detail yang menerima argumen `itemId` bertipe Int
        composable(
            route = "detail/{itemId}",
            arguments = listOf(
                navArgument("itemId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            // Mengambil nilai itemId dari argumen rute (default -1 jika null)
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1
            DetailItemScreen(navController, itemId)
        }
    }
}

@Composable
private fun HomeListScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Daftar Item")
        daftarItem.forEach { item ->
            Button(onClick = {
                // Navigasi ke rute detail sambil menyisipkan ID item yang dipilih
                navController.navigate("detail/${item.id}")
            }) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemScreen(navController: NavHostController, itemId: Int) {
    // Mencari data item yang cocok berdasarkan itemId yang diterima
    val item = daftarItem.find { it.id == itemId }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}