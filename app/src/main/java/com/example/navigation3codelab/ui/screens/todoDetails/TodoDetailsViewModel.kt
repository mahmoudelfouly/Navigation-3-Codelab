package com.example.navigation3codelab.ui.screens.todoDetails

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoDetailsViewModel(private val todo: String) : ViewModel() {

    private val _state = MutableStateFlow(TodoDetailsState(todo))
    val state = _state.asStateFlow()
}

data class TodoDetailsState(val todo: String)