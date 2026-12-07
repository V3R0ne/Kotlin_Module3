package com.example.todolist.task05

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*

@Composable
fun NavigationDemo() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home") {
        composable("Home") {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Text("Home", style = MaterialTheme.typography.headlineMedium)
                Text("Главный экран приложения")
                Button(onClick = { navController.navigate("Details") { launchSingleTop = true } }) {
                    Text("Открыть Details")
                }
            }
        }
        composable("Details") {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Text("Details", style = MaterialTheme.typography.headlineMedium)
                Text("Navigation Compose управляет переходами и стеком экранов.")
                Button(onClick = { navController.popBackStack() }) { Text("Назад на Home") }
            }
        }
    }
}
