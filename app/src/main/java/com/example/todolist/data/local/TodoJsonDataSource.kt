package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(context: Context) {
    private val assets = context.applicationContext.assets

    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        assets.open("todos.json").bufferedReader().use { reader ->
            val type = object : TypeToken<List<TodoItemDto>>() {}.type
            requireNotNull(Gson().fromJson<List<TodoItemDto>>(reader, type)) {
                "Файл todos.json не содержит список задач"
            }
        }
    }
}
