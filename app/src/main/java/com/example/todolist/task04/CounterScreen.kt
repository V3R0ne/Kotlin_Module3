package com.example.todolist.task04

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(counter: CounterViewModel = viewModel()) {
    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("Счётчик", style = MaterialTheme.typography.headlineMedium)
        Text("Значение: ${counter.count}", style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.testTag("counter_value"))
        Button(onClick = counter::increment) { Text("Увеличить") }
        Text("Поверните устройство: значение хранится во ViewModel и сохраняется при пересоздании Activity.")
    }
}
