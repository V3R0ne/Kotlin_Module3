package com.example.todolist.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.presentation.viewmodel.TodoViewModel

// Composition root: создание и связывание реализаций вне слоёв приложения.
class TodoViewModelFactory(context: Context) : ViewModelProvider.Factory {
    private val applicationContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(TodoViewModel::class.java))
        val repository = TodoRepositoryImpl(TodoJsonDataSource(applicationContext))
        @Suppress("UNCHECKED_CAST")
        return TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository)) as T
    }
}
