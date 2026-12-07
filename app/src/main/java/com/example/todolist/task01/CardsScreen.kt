package com.example.todolist.task01

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class LearningCard(val title: String, val description: String, @DrawableRes val imageResourceId: Int)

val learningCards = listOf(
    LearningCard("Коллекции Kotlin", "List хранит упорядоченные элементы. Set исключает повторы, а Map связывает ключи и значения.", R.drawable.card_collections),
    LearningCard("Jetpack Compose", "Интерфейс описывается функциями. Изменение состояния обновляет отображаемые компоненты.", R.drawable.card_compose),
    LearningCard("Material Design 3", "Цвета, типографика и формы создают единый визуальный язык приложения.", R.drawable.card_design),
    LearningCard("Состояние интерфейса", "remember сохраняет значение между рекомпозициями, а mutableStateOf делает его наблюдаемым.", R.drawable.card_compose),
    LearningCard("Архитектура", "Разделение данных, логики и интерфейса помогает развивать и проверять приложение.", R.drawable.card_collections),
    LearningCard("Практика каждый день", "Небольшие законченные задачи помогают закрепить знания и заметить прогресс.", R.drawable.card_design)
)

@Composable
fun CardsScreen(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("БИБЛИОТЕКА ЗНАНИЙ", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Text("Изучаем Android", style = MaterialTheme.typography.headlineMedium)
                Text("6 карточек · листайте и повторяйте", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(6.dp))
            }
        }
        items(learningCards, key = { it.title }) { card ->
            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Image(painterResource(card.imageResourceId), contentDescription = null, modifier = Modifier.size(64.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(card.title, style = MaterialTheme.typography.titleMedium)
                        Text(card.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
