package com.example.navigation3codelab.ui.scenes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

class ListDetailsScene<T : Any>(
    val list: NavEntry<T>,
    val details: NavEntry<T>,
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>
) : Scene<T> {

    override val entries: List<NavEntry<T>>
        get() = listOf(list, details)

    override val content: @Composable (() -> Unit)
        get() = {
            Row(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.weight(0.4f)) {
                    list.Content()
                }

                Column(modifier = Modifier.weight(0.6f)) {
                    details.Content()
                }
            }
        }

    companion object {
        const val LIST_KEY = "ListDetailsScene-List"
        const val DETAILS_KEY = "ListDetailsScene-Details"

        fun listPane() = mapOf(LIST_KEY to true)
        fun detailsPane() = mapOf(DETAILS_KEY to true)
    }
}