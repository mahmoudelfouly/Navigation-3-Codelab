package com.example.navigation3codelab.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3codelab.ui.screens.todoDetails.TodoDetailsScreen
import com.example.navigation3codelab.ui.screens.todoList.TodoListScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val navigationState = rememberNavigationState(
        startRoute = Route.TodoList,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember { Navigator(navigationState) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            TodoNavigationBar(
                selectedItem = navigationState.topLevelRoute,
                onChangeItem = { navigator.navigate(it) }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.TodoList> {
                        TodoListScreen(onClickTodo = { navigator.navigate(Route.TodoDetails(it)) })
                    }

                    entry<Route.TodoFavorites> {
                        TodoListScreen(onClickTodo = { navigator.navigate(Route.TodoDetails(it)) })
                    }

                    entry<Route.TodoDetails> {
                        TodoDetailsScreen(todo = it.todo)
                    }

                    entry<Route.Settings> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Settings")
                        }
                    }
                }
            ),
            onBack = navigator::goBack
        )
    }
}