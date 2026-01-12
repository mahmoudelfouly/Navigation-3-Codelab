package com.example.navigation3codelab.ui.screens.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.navigation3codelab.navigation.ResultStore

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    resultStore: ResultStore,
    onChangeSettingsClicked: () -> Unit
) {
    val current = resultStore.getResult<String>("main_settings") ?: "Default"
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = onChangeSettingsClicked) {
            Text(text = "Current settings: $current")
        }
    }
}