package com.example.serenefocus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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


@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview4(){
    SereneFocusTheme {
        SheetContent(onSave = {})
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PomodoroConfigSheet(onDismiss: () -> Unit){

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        SheetContent(onSave = onDismiss)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SheetContent(onSave: () -> Unit){
    var focusTime by remember { mutableStateOf(25) }
    var focusSets by remember { mutableStateOf(4) }
    var focusSetsDC by remember { mutableStateOf(focusSets-1) }
    var focusTimeDC by remember { mutableStateOf(5) }
    var focusTimeDL by remember { mutableStateOf(30) }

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
            value = focusSets,
            onValueChange = { focusSets = it },
            minValue = 1,
            maxValue = 60
        )
        NumberInputField(
            label = "MINUTOS DE TRABAJO",
            value = focusTime,
            onValueChange = { focusTime = it },
            minValue = 1,
            maxValue = 60
        )

        NumberInputField(
            label = "SETs DE DESCANZO CORTO",
            value = focusSetsDC,
            onValueChange = { focusSetsDC = it },
            minValue = 1,
            maxValue = 60
        )
        NumberInputField(
            label = "MINUTOS DE DESCANZO CORTO",
            value = focusTimeDC,
            onValueChange = { focusTimeDC = it },
            minValue = 1,
            maxValue = 60
        )

        NumberInputField(
            label = "MINUTOS DE DESCANZO LARGO",
            value = focusTimeDL,
            onValueChange = { focusTimeDL = it },
            minValue = 1,
            maxValue = 60
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onSave,
            modifier = Modifier.fillMaxWidth().height(56.dp),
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