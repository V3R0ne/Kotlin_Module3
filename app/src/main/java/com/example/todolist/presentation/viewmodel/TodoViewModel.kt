package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class TodoUiState(val tasks: List<TodoItem> = emptyList(), val loading: Boolean = true, val error: String? = null)

class TodoViewModel(private val getTodos: GetTodosUseCase, private val toggleTodo: ToggleTodoUseCase) : ViewModel() {
    private val mutableState = MutableStateFlow(TodoUiState())
    val state = mutableState.asStateFlow()
    private val operations = Mutex()

    init { load() }

    fun load() = viewModelScope.launch {
        operations.withLock {
            mutableState.value = mutableState.value.copy(loading = true, error = null)
            try {
                mutableState.value = TodoUiState(tasks = getTodos(), loading = false)
            } catch (error: Exception) {
                if (error is CancellationException) throw error
                mutableState.value = mutableState.value.copy(loading = false, error = "Не удалось загрузить задачи")
            }
        }
    }

    fun toggle(id: Int) = viewModelScope.launch {
        operations.withLock {
            try {
                toggleTodo(id)
                mutableState.value = TodoUiState(tasks = getTodos(), loading = false)
            } catch (error: Exception) {
                if (error is CancellationException) throw error
                mutableState.value = mutableState.value.copy(error = "Не удалось изменить статус задачи")
            }
        }
    }

}
