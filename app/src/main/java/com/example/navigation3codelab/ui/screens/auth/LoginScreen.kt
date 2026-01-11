package com.example.navigation3codelab.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel,
    sharedAuthViewModel: SharedAuthViewModel,
    onClickLogin: () -> Unit,
    onClickRegister: () -> Unit,
) {
    val localCounter by viewModel.counter.collectAsStateWithLifecycle()
    val sharedCounter by sharedAuthViewModel.counter.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = sharedAuthViewModel::pump) {
            Text(text = "Shared counter: $sharedCounter")
        }

        Button(onClick = viewModel::pump) {
            Text(text = "Shared counter: $localCounter")
        }

        Button(onClick = onClickLogin) {
            Text(text = "Login")
        }

        Button(onClick = onClickRegister) {
            Text(text = "Register")
        }
    }
}