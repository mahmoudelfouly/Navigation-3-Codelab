package com.example.navigation3codelab.ui.screens.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedAuthViewModel : ViewModel() {

    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()

    init {
        Log.d("TAG", "Init: SharedViewModel")
    }

    fun pump() {
        _counter.value++
    }

    override fun onCleared() {
        super.onCleared()

        Log.d("TAG", "onCleared: SharedViewModel")
    }
}