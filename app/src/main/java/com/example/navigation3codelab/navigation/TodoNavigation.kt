package com.example.navigation3codelab.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3codelab.ui.screens.todoDetails.TodoDetailsScreen
import com.example.navigation3codelab.ui.screens.todoList.TodoListScreen

@Composable
fun TodoNavigation(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Route.Todo.TodoList)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Todo.TodoList> {
                TodoListScreen(onClickTodo = { backStack.add(Route.Todo.TodoDetails(it)) })
            }

            entry<Route.Todo.TodoDetails> {
                TodoDetailsScreen(todo = it.todo)
            }
        }
    )
}