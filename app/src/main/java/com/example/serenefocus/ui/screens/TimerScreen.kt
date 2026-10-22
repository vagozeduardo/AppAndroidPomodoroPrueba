package com.example.serenefocus.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.serenefocus.ui.theme.SereneFocusTheme
import com.example.serenefocus.viewmodel.TimerViewModel
import androidx.compose.runtime.getValue
import com.example.serenefocus.viewmodel.PomodoroMode

@Preview(showBackground = true, name = "Vista previa")
@Composable
fun SereneFocusPreview3(){
    SereneFocusTheme {
        TimerScreen(onBack = {})
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    onBack: () -> Unit,
    timerViewModel: TimerViewModel = viewModel()
) {

    val timeLeft by timerViewModel.timeLeft.collectAsState()
    val currentSet by timerViewModel.currentSet.collectAsState()
    val isRunning by timerViewModel.isRunning.collectAsState()
    val totalTime by timerViewModel.totalTime.collectAsState()
    val currentMode by timerViewModel.currentMode.collectAsState()
    val sets by timerViewModel.totalSetsConfig.collectAsState()
    val pomodoroName by timerViewModel.pomodoroName.collectAsState()

    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val timeFormatted = String.format("%02d:%02d",minutes,seconds)

    val currentProgress = if(totalTime > 0) timeLeft.toFloat() / totalTime.toFloat() else 1f


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("$pomodoroName", style = MaterialTheme.typography.titleMedium)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                },
                actions = {
//                    IconButton(onClick = { /* Acción de info */ }) {
//                        Icon(Icons.Default.Info, contentDescription = "Información")
//                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Etiquetas superiores
            Text(
                text = "FOCUS TIME",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Set $currentSet/$sets",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelMedium
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = when(currentMode){
                    PomodoroMode.FOCUS -> "FOCUS TIME"
                    PomodoroMode.SHORT_BREAK -> "DESCANSO CORTO"
                    PomodoroMode.LONG_BREAK -> "DESCANSO LARGO"
                },

            )

            Spacer(modifier = Modifier.height(48.dp))

            // Tu componente del reloj que ya tienes
            PomodoroTimer(progress = currentProgress, timeString = timeFormatted) // 0.7f es mock para que se vea avanzado

            Spacer(modifier = Modifier.height(64.dp))

            // Botones de control (Pausa y Detener)
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botón principal (Pausar)
                FilledIconButton(
                    onClick = { timerViewModel.toggleTimer()},
                    modifier = Modifier.size(72.dp),
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = if (isRunning)Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = "Pausar/Iniciar",
                        modifier = Modifier.size(32.dp))
                }

                // Botón secundario (Detener)
                FilledTonalIconButton(
                    onClick = { timerViewModel.stopTimer()},
                    modifier = Modifier.size(72.dp),
                    shape = CircleShape,
                    enabled = !isRunning
                ) {
                    Icon(Icons.Default.Stop, contentDescription = "Detener", modifier = Modifier.size(24.dp))
                }
            }
        }
    }
}

@Composable
fun PomodoroTimer(progress: Float, timeString: String) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(240.dp)) {
        Canvas(modifier = Modifier.size(200.dp)) {
            drawArc(
                color = Color.LightGray.copy(alpha = 0.3f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )
            drawArc(
                color = Color(0xFF6750A4),
                startAngle = -90f,
                sweepAngle = 360 * progress,
                useCenter = false,
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Text("$timeString", style = MaterialTheme.typography.displayMedium)
    }
}