package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(private val loadItems: suspend () -> List<TodoItemDto>) : TodoRepository {
    constructor(source: TodoJsonDataSource) : this(source::getTodos)

    private val mutex = Mutex()
    private var items: List<TodoItem>? = null

    private suspend fun loaded(): List<TodoItem> = items ?: loadItems().map { it.toDomain() }.also { items = it }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock { loaded().toList() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            val current = loaded()
            require(current.any { it.id == id }) { "Задача не найдена: $id" }
            items = current.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }
}
