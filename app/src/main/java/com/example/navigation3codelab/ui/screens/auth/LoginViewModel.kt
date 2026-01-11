package com.example.navigation3codelab.ui.screens.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel : ViewModel() {

    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()

    fun pump() {
        _counter.value++
    }

    init {
        Log.d("TAG", "Init: LoginViewModel")
    }
    override fun onCleared() {
        super.onCleared()

        Log.d("TAG", "onCleared: LoginViewModel")
    }
}