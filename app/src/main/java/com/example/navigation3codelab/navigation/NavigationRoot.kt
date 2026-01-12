package com.example.navigation3codelab.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3codelab.ui.scenes.ListDetailsScene
import com.example.navigation3codelab.ui.scenes.rememberListDetailsSceneStrategy
import com.example.navigation3codelab.ui.screens.settings.ChangeSettingsScreen
import com.example.navigation3codelab.ui.screens.settings.SettingsScreen
import com.example.navigation3codelab.ui.screens.todoDetails.TodoDetailsScreen
import com.example.navigation3codelab.ui.screens.todoList.TodoListScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val navigationState = rememberNavigationState(
        startRoute = Route.TodoList,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember { Navigator(navigationState) }
    val resultStore = rememberResultStore()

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
            sceneStrategy = rememberListDetailsSceneStrategy(),
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.TodoList>(
                        metadata = ListDetailsScene.listPane()
                    ) {
                        TodoListScreen(onClickTodo = { navigator.navigate(Route.TodoDetails(it)) })
                    }

                    entry<Route.TodoFavorites>(
                        metadata = ListDetailsScene.listPane()
                    ) {
                        TodoListScreen(onClickTodo = { navigator.navigate(Route.TodoDetails(it)) })
                    }

                    entry<Route.TodoDetails>(
                        metadata = ListDetailsScene.detailsPane()
                    ) {
                        TodoDetailsScreen(todo = it.todo)
                    }

                    entry<Route.Settings> {
                        SettingsScreen(
                            resultStore = resultStore,
                            onChangeSettingsClicked = {
                                navigator.navigate(Route.ChangeSettings)
                            }
                        )
                    }

                    entry<Route.ChangeSettings> {
                        ChangeSettingsScreen(
                            resultStore = resultStore,
                            onClickSave = {
                                navigator.goBack()
                            }
                        )
                    }
                }
            ),
            onBack = navigator::goBack
        )
    }
}