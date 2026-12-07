package com.example.todolist

import com.example.todolist.ui.theme.Module3Theme
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.*
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todolist.navigation.TodoApp
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule
    val compose = createComposeRule()

    @Before
    fun launchTodo() {
        compose.setContent {
            Module3Theme { TodoApp(WindowWidthSizeClass.Compact) }
        }
        compose.waitUntil(timeoutMillis = 10_000) {
            compose.onAllNodesWithTag("todo_row_3").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun displaysAllThreeTasksFromJson() {
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
        compose.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesCompletion() {
        val checkbox = compose.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true)
        checkbox.assertIsOff().performClick()
        compose.waitUntil(timeoutMillis = 5_000) {
            compose.onAllNodes(SemanticsMatcher.expectValue(SemanticsProperties.ToggleableState, ToggleableState.On) and hasTestTag("todo_checkbox_1"), useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        checkbox.assertIsOn()
    }

    @Test
    fun navigatesFromListToDetailAndBack() {
        compose.onNodeWithTag("todo_row_1").performClick()
        compose.onNodeWithTag("todo_detail").assertIsDisplayed()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithTag("todo_back").performClick()
        compose.onNodeWithTag("todo_list").assertIsDisplayed()
        compose.onNodeWithTag("todo_row_1").assertIsDisplayed()
        compose.onNodeWithTag("todo_detail").assertDoesNotExist()
    }
}
