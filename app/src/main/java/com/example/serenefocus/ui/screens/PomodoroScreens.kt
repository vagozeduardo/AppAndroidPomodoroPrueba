package com.example.serenefocus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.serenefocus.ui.theme.SereneFocusTheme
import com.example.serenefocus.viewmodel.TimerViewModel


@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview(){
    SereneFocusTheme {
        SereneFocusApp()
    }
}

enum class Screen{
    Home,
    History,
    Settings,
    Timer
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SereneFocusApp(
    timerViewModel: TimerViewModel = viewModel()
) {
    var currentScreen by remember { mutableStateOf(Screen.Home) }

    if (currentScreen == Screen.Timer){
        TimerScreen(
            onBack = {currentScreen = Screen.Home},
            timerViewModel = timerViewModel
        )
    }else{
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Serene Focus", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        Icon(Icons.Default.Spa, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentScreen == Screen.Home,
                        onClick = { currentScreen = Screen.Home },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Inicio") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == Screen.History,
                        onClick = { currentScreen = Screen.History },
                        icon = { Icon(Icons.Default.History, null) },
                        label = { Text("Historial") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == Screen.Settings,
                        onClick = { currentScreen = Screen.Settings },
                        icon = { Icon(Icons.Default.Settings, null) },
                        label = { Text("Ajustes") }
                    )
                }
            }
        ) { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {
                when (currentScreen) {
                    Screen.Home -> HomeScreen(
                        onStarTimer = {currentScreen = Screen.Timer},
                        timerViewModel = timerViewModel
                    )
                    Screen.History -> HistoryScreen()
                    else -> Text("Pantalla en desarrollo")
                }
            }
        }
    }
}
