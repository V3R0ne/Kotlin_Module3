package com.example.todolist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.task01.CardsScreen
import com.example.todolist.task04.CounterScreen
import com.example.todolist.task05.NavigationDemo
import com.example.todolist.task06.AdaptiveScreen
import com.example.todolist.navigation.TodoApp
import com.example.todolist.ui.theme.Module3Theme

class MainActivity : ComponentActivity() {
    companion object { const val TAG = "Module3Lifecycle" }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            Module3Theme {
                var selected by rememberSaveable { mutableIntStateOf(0) }
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(Modifier.fillMaxSize().safeDrawingPadding()) {
                        if (selected != 0) {
                            TextButton(onClick = { selected = 0 }) { Text("← Все задания") }
                        }
                        Box(Modifier.weight(1f)) {
                            when (selected) {
                                1, 2 -> CardsScreen()
                                3 -> LifecycleScreen()
                                4 -> CounterScreen()
                                5 -> NavigationDemo()
                                6 -> AdaptiveScreen(width)
                                7, 8 -> TodoApp(width)
                                else -> TaskMenu { selected = it }
                            }
                        }
                    }
                }
            }
        }
    }
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { Log.d(TAG, "onPause"); super.onPause() }
    override fun onStop() { Log.d(TAG, "onStop"); super.onStop() }
    override fun onDestroy() { Log.d(TAG, "onDestroy"); super.onDestroy() }
}

@Composable
private fun TaskMenu(onSelect: (Int) -> Unit) {
    val titles = listOf("Прокручиваемый список", "Тема приложения", "Жизненный цикл Activity",
        "Счётчик и ViewModel", "Навигация Home → Details", "Адаптивный интерфейс",
        "TodoList: Clean Architecture", "TodoList: тесты")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Модуль 3", style = MaterialTheme.typography.headlineMedium)
        Text("Kotlin • Jetpack Compose", style = MaterialTheme.typography.bodyLarge)
        titles.forEachIndexed { index, title ->
            OutlinedButton(onClick = { onSelect(index + 1) }, modifier = Modifier.fillMaxWidth()) {
                Text("${index + 1}. $title")
            }
        }
    }
}

@Composable
private fun LifecycleScreen() {
    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Жизненный цикл Activity", style = MaterialTheme.typography.headlineMedium)
        Text("Откройте Logcat и задайте фильтр tag:Module3Lifecycle. Сверните приложение, вернитесь в него, затем поверните устройство.")
        Text("При повороте Activity пересоздаётся: onPause → onStop → onDestroy → onCreate → onStart → onResume.")
    }
}
