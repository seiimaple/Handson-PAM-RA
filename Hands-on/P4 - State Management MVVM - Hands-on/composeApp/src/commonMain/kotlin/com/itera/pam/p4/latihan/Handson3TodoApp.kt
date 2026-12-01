package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 1. Model data dan UI State
data class Todo(val id: Int, val text: String, val done: Boolean)

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

// 2. ViewModel untuk mengelola state dan logika bisnis (MVVM)
class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    // Memperbarui teks input setiap kali pengguna mengetik
    fun onInputChange(text: String) {
        _uiState.update { it.copy(input = text) }
    }

    // Menambahkan item Todo baru jika input tidak kosong, lalu mereset input
    fun addTodo() {
        _uiState.update { state ->
            val trimmedInput = state.input.trim()
            if (trimmedInput.isBlank()) {
                state
            } else {
                val newTodo = Todo(
                    id = state.todos.size,
                    text = trimmedInput,
                    done = false
                )
                state.copy(
                    todos = state.todos + newTodo,
                    input = ""
                )
            }
        }
    }

    // Membalikkan status `done` (true/false) pada Todo yang sesuai dengan id
    fun toggleTodo(id: Int) {
        _uiState.update { state ->
            val updatedTodos = state.todos.map { todo ->
                if (todo.id == id) todo.copy(done = !todo.done) else todo
            }
            state.copy(todos = updatedTodos)
        }
    }
}

// 3. Compose UI yang hanya mengamati state dan mengirim event ke ViewModel
@Composable
fun Handson3Screen(viewModel: TodoViewModel = viewModel { TodoViewModel() }) {
    // Mengamati StateFlow sebagai Compose State agar UI recompose otomatis saat berubah
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Latihan 3: Todo App dengan ViewModel")

        Spacer(modifier = Modifier.height(12.dp))

        // Area input todo dan tombol Tambah
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = uiState.input,
                onValueChange = viewModel::onInputChange,
                label = { Text("Tugas baru") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { viewModel.addTodo() }) {
                Text("Tambah")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Daftar todo menggunakan LazyColumn agar efisien saat item bertambah banyak
        LazyColumn {
            items(uiState.todos, key = { it.id }) { todo ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = { viewModel.toggleTodo(todo.id) }
                    )
                    Text(
                        text = todo.text,
                        textDecoration = if (todo.done) {
                            TextDecoration.LineThrough
                        } else {
                            TextDecoration.None
                        }
                    )
                }
            }
        }
    }
}