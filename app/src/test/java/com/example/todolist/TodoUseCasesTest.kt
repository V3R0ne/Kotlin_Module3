package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoUseCasesTest {
    private fun repository() = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
        )
    }

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        val tasks = GetTodosUseCase(repository())()
        assertEquals(3, tasks.size)
        assertEquals(listOf(1, 2, 3), tasks.map { it.id })
        assertEquals("Купить молоко", tasks.first().title)
    }

    @Test
    fun toggleTodoChangesCompletionAndKeepsOtherTasks() = runBlocking {
        val repository = repository()
        val getTodos = GetTodosUseCase(repository)
        val toggle = ToggleTodoUseCase(repository)
        val before = getTodos()
        toggle(1)
        val after = getTodos()
        assertFalse(before.first().isCompleted)
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggle(1)
        assertEquals(before, getTodos())
    }
}
