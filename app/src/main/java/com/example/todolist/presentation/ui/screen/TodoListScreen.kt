package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.ui.component.TodoRow
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(state: TodoUiState, onOpen: (Int) -> Unit, onToggle: (Int) -> Unit, onRetry: () -> Unit,
                   modifier: Modifier = Modifier) {
    Column(modifier.testTag("todo_list").padding(16.dp)) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        Text("Выполнено: ${state.tasks.count { it.isCompleted }} из ${state.tasks.size}",
            modifier = Modifier.padding(vertical = 8.dp))
        if (state.loading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            state.error?.let { message ->
                Text(message, color = MaterialTheme.colorScheme.error)
                TextButton(onClick = onRetry) { Text("Повторить") }
            }
            if (state.tasks.isEmpty() && state.error == null) Text("Задач пока нет")
            LazyColumn {
                items(state.tasks, key = { it.id }) { task ->
                    TodoRow(task, onOpen = { onOpen(task.id) }, onToggle = { onToggle(task.id) })
                    HorizontalDivider()
                }
            }
        }
    }
}
