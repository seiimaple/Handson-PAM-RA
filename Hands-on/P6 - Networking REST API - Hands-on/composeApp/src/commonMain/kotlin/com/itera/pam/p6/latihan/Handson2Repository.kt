package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Repository sebagai perantara antara sumber data (Ktor API) dan state holder
class UserRepository {
    suspend fun getUsers(): List<RemoteUser> = fetchUsers()
}

// Sealed class untuk merepresentasikan seluruh kemungkinan status UI secara terbatas dan aman
sealed class UiState {
    data object Loading : UiState()
    data class Success(val users: List<RemoteUser>) : UiState()
    data class Error(val message: String) : UiState()
}

class UserListStateHolder(
    private val repository: UserRepository = UserRepository()
) {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    suspend fun load() {
        // 1. Set status menjadi Loading sebelum memulai request ke network
        _state.value = UiState.Loading

        try {
            // 2. Ambil daftar user melalui repository
            val users = repository.getUsers()
            // 3. Jika berhasil, perbarui state dengan data yang didapat
            _state.value = UiState.Success(users)
        } catch (e: Exception) {
            // 4. Jika terjadi error (misalnya jaringan putus), simpan pesan error ke state
            _state.value = UiState.Error(e.message ?: "Terjadi kesalahan")
        }
    }
}

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Repository Pattern & Loading State")
        Text("Lengkapi TODO di UserListStateHolder.load(), lalu lihat Solusi 2 untuk contoh penggunaannya di Compose.")
    }
}