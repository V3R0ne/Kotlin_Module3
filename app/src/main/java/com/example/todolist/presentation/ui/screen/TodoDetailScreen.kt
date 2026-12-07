package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem?, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.testTag("todo_detail").verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TextButton(onClick = onBack, modifier = Modifier.testTag("todo_back")) { Text("Назад") }
        if (task == null) {
            Text("Задача не найдена", style = MaterialTheme.typography.titleLarge)
        } else {
            Text(task.title, style = MaterialTheme.typography.headlineMedium)
            Text(task.description, style = MaterialTheme.typography.bodyLarge)
            Text("Статус: " + if (task.isCompleted) "Выполнена" else "Не выполнена")
        }
    }
}
