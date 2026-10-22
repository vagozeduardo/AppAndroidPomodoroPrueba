package com.example.serenefocus.ui.screens

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.serenefocus.ui.theme.SereneFocusTheme
import com.example.serenefocus.viewmodel.TimerViewModel


@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview2(){
    SereneFocusTheme {
        HomeScreen(
            onStarTimer = {},
            timerViewModel = TimerViewModel()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onStarTimer: () -> Unit,
    timerViewModel: TimerViewModel
) {

    var showConfigSheet by remember {mutableStateOf(false)}
    val sets by timerViewModel.totalSetsConfig.collectAsState()
    val focusTime by timerViewModel.focusTimeMin.collectAsState()
    val breakTime by timerViewModel.shortBreakMin.collectAsState()
    val pomodoroName by timerViewModel.pomodoroName.collectAsState()

    var isEditingName by remember { mutableStateOf(false) }
    var tempName by remember(pomodoroName) { mutableStateOf(pomodoroName) }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text("FAVORITOS", style = MaterialTheme.typography.labelSmall)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp)
        ) {
            SuggestionChip(
                onClick = {},
                label = { Text("Programar") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar 2") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )

            SuggestionChip(
                onClick = {},
                label = { Text("Ensayo2") },
                icon = { Icon(Icons.Default.MenuBook, null, Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar 3.2.31 HOLA") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )

            SuggestionChip(
                onClick = {},
                label = { Text("Ensayo3") },
                icon = { Icon(Icons.Default.MenuBook, null, Modifier.size(16.dp)) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    modifier = Modifier,
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,

                ) {

                    if (isEditingName){
                        OutlinedTextField(
                            value = tempName,
                            onValueChange = {tempName = it},
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = MaterialTheme.typography.titleMedium,
                            trailingIcon = {
                                IconButton(onClick = {
                                    timerViewModel.updatePomodoroName(tempName)
                                    isEditingName = false
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Guardar Nombre"
                                    )
                                }
                            }
                        )
                    }else{
                        Text(
                            text = pomodoroName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.pointerInput(Unit){
                                detectTapGestures(
                                    onDoubleTap = {
                                        tempName = pomodoroName
                                        isEditingName = true
                                    }
                                )
                            }
                        )
                    }
                    Spacer(modifier = Modifier
                        .width(150.dp)
                        .height(2.dp))
                    IconButton(onClick = {showConfigSheet = true}) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Configuracion"
                            )
                    }
                }
                Text("$sets Sets x $focusTime Min", style = MaterialTheme.typography.headlineMedium)
                Text("Descansos: $breakTime min", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onStarTimer) {
                    Icon(Icons.Default.PlayArrow, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Iniciar")
                }
            }
        }

        Spacer(modifier = Modifier.height(100.dp))

        val mockPresets = listOf(
            "Programar" to "4 sets x 25 min",
            "Lectura" to "2 sets x 30 min",
            "Ensayo" to "3 sets x 20 min",
            "Diseño UI" to "4 sets x 25 min",
            "Matemáticas" to "2 sets x 45 min"
        )
        Text("GRUPOS", style = MaterialTheme.typography.labelSmall)
        Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
            SuggestionChip(
                onClick = {},
                label = { Text("Programar") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar 2") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )

            SuggestionChip(
                onClick = {},
                label = { Text("Ensayo2") },
                icon = { Icon(Icons.Default.MenuBook, null, Modifier.size(16.dp)) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Programar 3.2.31 HOLA") },
                icon = { Icon(Icons.Default.FavoriteBorder, null,Modifier.size(16.dp)) }
            )

            SuggestionChip(
                onClick = {},
                label = { Text("Ensayo3") },
                icon = { Icon(Icons.Default.MenuBook, null, Modifier.size(16.dp)) }
            )

        }

    }

    if (showConfigSheet) {
        PomodoroConfigSheet(
            timerViewModel = timerViewModel,
            onDismiss = { showConfigSheet = false }
        )
    }

}