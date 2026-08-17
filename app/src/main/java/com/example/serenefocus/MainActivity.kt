package com.example.serenefocus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.serenefocus.ui.screens.SereneFocusApp
import com.example.serenefocus.ui.theme.SereneFocusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SereneFocusTheme{

                SereneFocusApp()

            }
        }
    }
}