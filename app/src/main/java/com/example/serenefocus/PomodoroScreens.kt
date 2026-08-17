package com.example.serenefocus

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.serenefocus.ui.theme.SereneFocusTheme

/**

Serene Focus App - Jetpack Compose (Kotlin)


Este código implementa las pantallas principales de la aplicación Pomodoro

siguiendo el sistema de diseño Serene Focus.
 */

@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview(){
    SereneFocusTheme {
        SereneFocusApp()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SereneFocusApp() {
    var currentScreen by remember { mutableStateOf("Home") }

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
                    selected = currentScreen == "Home",
                    onClick = { currentScreen = "Home" },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = currentScreen == "History",
                    onClick = { currentScreen = "History" },
                    icon = { Icon(Icons.Default.History, null) },
                    label = { Text("Historial") }
                )
                NavigationBarItem(
                    selected = currentScreen == "Settings",
                    onClick = { currentScreen = "Settings" },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Ajustes") }
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "Home" -> HomeScreen()
                "History" -> HistoryScreen()
                else -> Text("Pantalla en desarrollo")
            }
        }
    }

}

@Composable
fun HomeScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("FAVORITOS", style = MaterialTheme.typography.labelSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 8.dp)) {
            SuggestionChip(onClick = {}, label = { Text("Programar") }, icon = { Icon(Icons.Default.FavoriteBorder, null, Modifier.size(16.dp)) })
            SuggestionChip(onClick = {}, label = { Text("Ensayo") }, icon = { Icon(Icons.Default.MenuBook, null, Modifier.size(16.dp)) })
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("4 Sets x 25 Min", style = MaterialTheme.typography.headlineMedium)
                Text("Descansos: 5 min", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {}) {
                    Icon(Icons.Default.PlayArrow, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Iniciar")
                }
            }
        }
    }

}

@Composable
fun HistoryScreen() {
    val historyItems = listOf("Programar", "Ensayo", "Lectura", "Diseño")
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("HISTORIAL", style = MaterialTheme.typography.labelSmall) }
        items(historyItems) { item ->
            ListItem(
                headlineContent = { Text(item) },
                supportingContent = { Text("Hace 2 horas") },
                leadingContent = {
                    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.secondaryContainer) {
                        Text(item.first().toString(), modifier = Modifier.padding(8.dp))
                    }
                },
                trailingContent = { Icon(Icons.Default.ChevronRight, null) }
            )
        }
    }
}

@Composable
fun PomodoroTimer(progress: Float) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(240.dp)) {
        Canvas(modifier = Modifier.size(200.dp)) {
            drawArc(
                color = androidx.compose.ui.graphics.Color.LightGray.copy(alpha = 0.3f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )
            drawArc(
                color = androidx.compose.ui.graphics.Color(0xFF6750A4),
                startAngle = -90f,
                sweepAngle = 360 * progress,
                useCenter = false,
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Text("25:00", style = MaterialTheme.typography.displayMedium)
    }
}
