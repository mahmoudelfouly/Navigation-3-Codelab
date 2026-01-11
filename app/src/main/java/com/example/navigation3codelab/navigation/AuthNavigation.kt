package com.example.navigation3codelab.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3codelab.ui.screens.auth.LoginScreen
import com.example.navigation3codelab.ui.screens.auth.LoginViewModel
import com.example.navigation3codelab.ui.screens.auth.RegisterScreen
import com.example.navigation3codelab.ui.screens.auth.RegisterViewModel
import com.example.navigation3codelab.ui.screens.auth.SharedAuthViewModel

@Composable
fun AuthNavigation(modifier: Modifier = Modifier, onLogin: () -> Unit) {
    val backStack = rememberNavBackStack(Route.Auth.Login)

    val sharedViewModel = viewModel { SharedAuthViewModel() }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Auth.Login> {
                LoginScreen(
                    viewModel = viewModel { LoginViewModel() },
                    sharedAuthViewModel = sharedViewModel,
                    onClickLogin = onLogin,
                    onClickRegister = {
                        backStack.add(Route.Auth.Register)
                    }
                )
            }

            entry<Route.Auth.Register> {
                RegisterScreen(
                    viewModel = viewModel { RegisterViewModel() },
                    sharedAuthViewModel = sharedViewModel
                )
            }
        }
    )
}