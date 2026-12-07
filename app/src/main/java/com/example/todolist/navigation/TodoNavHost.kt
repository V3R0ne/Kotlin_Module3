package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.di.TodoViewModelFactory
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoApp(windowWidthSizeClass: WindowWidthSizeClass) {
    val context = LocalContext.current.applicationContext
    val factory = remember(context) { TodoViewModelFactory(context) }
    val todoViewModel: TodoViewModel = viewModel(key = "todo", factory = factory)
    TodoNavHost(windowWidthSizeClass, todoViewModel)
}

@Composable
fun TodoNavHost(windowWidthSizeClass: WindowWidthSizeClass, todoViewModel: TodoViewModel) {
    val state by todoViewModel.state.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val wide = windowWidthSizeClass != WindowWidthSizeClass.Compact
    val openTask: (Int) -> Unit = { id ->
        navController.navigate("detail/$id") {
            popUpTo("list")
            launchSingleTop = true
        }
    }
    val back: () -> Unit = { navController.popBackStack(); Unit }
    Surface(Modifier.fillMaxSize()) {
        NavHost(navController = navController, startDestination = "list") {
            composable("list") {
                Row(Modifier.fillMaxSize()) {
                    TodoListScreen(state, onOpen = openTask, onToggle = { todoViewModel.toggle(it) },
                        onRetry = { todoViewModel.load() }, modifier = Modifier.weight(1f).fillMaxHeight())
                    if (wide) {
                        VerticalDivider()
                        Box(Modifier.weight(1f).fillMaxHeight().padding(24.dp)) { Text("Выберите задачу из списка") }
                    }
                }
            }
            composable("detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { detailEntry ->
                val id = detailEntry.arguments?.getInt("id")
                Row(Modifier.fillMaxSize()) {
                    if (wide) {
                        TodoListScreen(state, onOpen = openTask, onToggle = { todoViewModel.toggle(it) },
                            onRetry = { todoViewModel.load() }, modifier = Modifier.weight(1f).fillMaxHeight())
                        VerticalDivider()
                    }
                    TodoDetailScreen(state.tasks.find { it.id == id }, onBack = back,
                        modifier = Modifier.weight(1f).fillMaxHeight())
                }
            }
        }
    }
}
