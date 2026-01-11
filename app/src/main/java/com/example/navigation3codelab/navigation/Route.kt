package com.example.navigation3codelab.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object Auth : Route {
        @Serializable
        data object Login : Route

        @Serializable
        data object Register : Route
    }

    @Serializable
    data object Todo : Route {
        @Serializable
        data object TodoList : Route

        @Serializable
        data class TodoDetails(val todo: String) : Route
    }
}