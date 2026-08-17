package com.example.serenefocus.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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