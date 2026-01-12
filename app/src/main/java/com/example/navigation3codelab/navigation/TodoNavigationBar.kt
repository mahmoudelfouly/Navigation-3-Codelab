package com.example.navigation3codelab.navigation

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey

@Composable
fun TodoNavigationBar(
    modifier: Modifier = Modifier,
    selectedItem: NavKey,
    onChangeItem: (NavKey) -> Unit
) {
    BottomAppBar(modifier = modifier) {
        TOP_LEVEL_DESTINATIONS.forEach { (dest, data) ->
            NavigationBarItem(
                selected = selectedItem == dest,
                onClick = { onChangeItem(dest) },
                icon = {
                    Icon(imageVector = data.icon, contentDescription = data.title)
                },
                label = {
                    Text(text = data.title)
                }
            )
        }
    }
}