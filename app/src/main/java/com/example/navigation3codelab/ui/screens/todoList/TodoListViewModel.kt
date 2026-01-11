package com.example.navigation3codelab.ui.screens.todoList

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoListViewModel : ViewModel() {

    private val _todos = MutableStateFlow((1..100).map { "Todo No.$it" })
    val todos = _todos.asStateFlow()
}