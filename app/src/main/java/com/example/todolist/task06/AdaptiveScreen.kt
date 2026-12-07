package com.example.todolist.task06

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AdaptiveScreen(widthSizeClass: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val topics = listOf("Kotlin" to "Язык разработки Android-приложений.",
        "Compose" to "Декларативный пользовательский интерфейс.",
        "ViewModel" to "Состояние экрана переживает изменение конфигурации.",
        "Navigation" to "Переходы между экранами и стек возврата.")
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Адаптивный интерфейс", style = MaterialTheme.typography.headlineSmall)
        Text("Класс ширины: $widthSizeClass")
        when (widthSizeClass) {
            WindowWidthSizeClass.Compact -> {
                Text("Одна колонка")
                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    itemsIndexed(topics) { index, item ->
                        TopicCard(item.first) { selected = index }
                    }
                    item { TopicDetails(topics[selected]) }
                }
            }
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                Text("Две колонки: список и детали")
                Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        itemsIndexed(topics) { index, item -> TopicCard(item.first) { selected = index } }
                    }
                    Box(Modifier.weight(1f)) { TopicDetails(topics[selected]) }
                }
            }
            else -> Unit
        }
    }
}

@Composable
private fun TopicCard(title: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(title, Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun TopicDetails(item: Pair<String, String>) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(item.first, style = MaterialTheme.typography.headlineSmall)
            Text(item.second)
        }
    }
}
