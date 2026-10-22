package com.example.serenefocus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.serenefocus.ui.theme.SereneFocusTheme
import com.example.serenefocus.viewmodel.TimerViewModel


@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview4() {
    SereneFocusTheme {
        SheetContent(
            workSets = 4,
            onWorkSetsChange = {},
            workMin = 25,
            onWorkMinChange = {},
            breakMin = 5,
            onBreakMinChange = {},
            longBreakMin = 30,
            onlongBreakMinChange = {},
            onSave = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PomodoroConfigSheet(
    timerViewModel: TimerViewModel,
    onDismiss: () -> Unit
) {

    val currentWorkSets by timerViewModel.totalSetsConfig.collectAsState()
    val currentWorkMin by timerViewModel.focusTimeMin.collectAsState()
    val currentBreakMin by timerViewModel.shortBreakMin.collectAsState()
    val currentLongBreakMin by timerViewModel.longBreakMin.collectAsState()

    var tempWorkSets by remember { mutableStateOf(currentWorkSets) }
    var tempWorkMin by remember { mutableStateOf(currentWorkMin) }
    var tempBreakMin by remember { mutableStateOf(currentBreakMin) }
    var tempLongBreakMin by remember { mutableStateOf(currentLongBreakMin) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        SheetContent(
            workSets = tempWorkSets,
            onWorkSetsChange = { tempWorkSets = it },
            workMin = tempWorkMin,
            onWorkMinChange = { tempWorkMin = it },
            breakMin = tempBreakMin,
            onBreakMinChange = { tempBreakMin = it },
            longBreakMin = tempLongBreakMin,
            onlongBreakMinChange = { tempLongBreakMin = it },
            onSave = {
                timerViewModel.updateConfig(
                    workSets = tempWorkSets,
                    workMin = tempWorkMin,
                    breakMin = tempBreakMin,
                    longBreakMin = tempLongBreakMin
                )
                onDismiss()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SheetContent(
    workSets: Int,
    onWorkSetsChange: (Int) -> Unit,
    workMin: Int,
    onWorkMinChange: (Int) -> Unit,
    breakMin: Int,
    onBreakMinChange: (Int) -> Unit,
    longBreakMin: Int,
    onlongBreakMinChange: (Int) -> Unit,
    onSave: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 32.dp), // Espacio para el botón de guardar
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Configurar Pomodoro",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        NumberInputField(
            label = "SETs DE TRABAJO",
            value = workSets,
            onValueChange = onWorkSetsChange,
            minValue = 1,
            maxValue = 10
        )
        NumberInputField(
            label = "MINUTOS DE TRABAJO",
            value = workMin,
            onValueChange = onWorkMinChange,
            minValue = 1,
            maxValue = 60
        )

        NumberInputField(
            label = "SETs DE DESCANZO CORTO",
            value = if (workSets > 1) workSets - 1 else 1,
            onValueChange = {},
            minValue = 1,
            maxValue = 10
        )
        NumberInputField(
            label = "MINUTOS DE DESCANZO CORTO",
            value = breakMin,
            onValueChange = onBreakMinChange,
            minValue = 1,
            maxValue = 30
        )

        NumberInputField(
            label = "MINUTOS DE DESCANZO LARGO",
            value = longBreakMin,
            onValueChange = onlongBreakMinChange,
            minValue = 1,
            maxValue = 60
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
        ) {
            Text("Guardar Cambios")
        }
    }
}

@Composable
fun NumberInputField(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit,
    minValue: Int = 1,
    maxValue: Int = 60
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Label del parámetro
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )

            // Botón (-)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // -
                IconButton(
                    onClick = {
                        if (value > minValue) onValueChange(value - 1)
                    },
                    enabled = value > minValue
                ) {
                    Text("-", style = MaterialTheme.typography.titleLarge)
                }

                // teclado
                OutlinedTextField(
                    value = value.toString(),
                    onValueChange = { input ->
                        if (input.isEmpty()) {
                            onValueChange(minValue)
                        } else {
                            val parsed = input.toIntOrNull()
                            if (parsed != null) {
                                // Clamp del valor dentro del rango permitido (evita negativos y > maxValue)
                                val clamped = parsed.coerceIn(minValue, maxValue)
                                onValueChange(clamped)
                            }
                        }
                    },
                    modifier = Modifier.width(64.dp),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                // Botón (+)
                IconButton(
                    onClick = {
                        if (value < maxValue) onValueChange(value + 1)
                    },
                    enabled = value < maxValue
                ) {
                    Text("+", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}