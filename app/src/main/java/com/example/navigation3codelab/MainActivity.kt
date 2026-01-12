package com.example.navigation3codelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.navigation3codelab.navigation.NavigationRoot
import com.example.navigation3codelab.ui.theme.Navigation3CodelabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Navigation3CodelabTheme {
                NavigationRoot()
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Navigation3CodelabTheme {
        NavigationRoot()
    }
}