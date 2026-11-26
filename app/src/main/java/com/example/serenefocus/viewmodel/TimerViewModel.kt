package com.example.serenefocus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.serenefocus.data.repository.SereneFocusRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class PomodoroMode{
    FOCUS,
    SHORT_BREAK,
    LONG_BREAK
}

class TimerViewModel : ViewModel() {
    // valores por defecto
    private val _focusTimeMin = MutableStateFlow(25)
    private val _shortBreakMin = MutableStateFlow(5)
    private val _longBreakMin = MutableStateFlow(30)
    private val _totalSetsConfig = MutableStateFlow(4)
    private val _pomodoroName = MutableStateFlow("Mi Pomodoro")

    // private val repository: SereneFocusRepository
    private var currentLogId: Long? = null

    val focusTimeMin: StateFlow<Int> = _focusTimeMin.asStateFlow()
    val shortBreakMin: StateFlow<Int> = _shortBreakMin.asStateFlow()
    val longBreakMin: StateFlow<Int> = _longBreakMin.asStateFlow()
    val totalSetsConfig: StateFlow<Int> = _totalSetsConfig.asStateFlow()
    val pomodoroName: StateFlow<String> = _pomodoroName.asStateFlow()

    // hilo de ejecucion del reloj
    private var timerJob: Job? = null

    private val _timeLeft = MutableStateFlow(_focusTimeMin.value * 60)
    private val _currentSet = MutableStateFlow(1)
    private val _isRunning = MutableStateFlow(false)
    private val _totalTime = MutableStateFlow(_focusTimeMin.value * 60)
    private val _currentMode= MutableStateFlow(PomodoroMode.FOCUS)

    val timeLeft: StateFlow<Int> = _timeLeft.asStateFlow()
    val currentSet: StateFlow<Int> = _currentSet.asStateFlow()
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()
    val totalTime: StateFlow<Int> = _totalTime.asStateFlow()
    val currentMode: StateFlow<PomodoroMode> = _currentMode.asStateFlow()

    fun toggleTimer(){
        if (_isRunning.value){
            pauseTimer()
        }else{
            startTimer()
        }
    }

    private fun startTimer(){
        _isRunning.value = true
        timerJob = viewModelScope.launch {
            while (_isRunning.value){
                if (_timeLeft.value > 0){
                    delay(1000L)
                    _timeLeft.value -= 1
                }else{
                    onPhaseComplete()
                }
            }
        }
    }

    private fun onPhaseComplete(){
        when(_currentMode.value){
            PomodoroMode.FOCUS -> {
                if (_currentSet.value < _totalSetsConfig.value) {
                    // Si aún no terminamos los 4 sets, toca Descanso Corto
                    _currentMode.value = PomodoroMode.SHORT_BREAK
                    setupTimer(_shortBreakMin.value)
                } else {
                    // Si ya completamos el Set 4, toca Descanso Largo
                    _currentMode.value = PomodoroMode.LONG_BREAK
                    setupTimer(_longBreakMin.value)
                }
            }
            PomodoroMode.SHORT_BREAK -> {
                _currentSet.value += 1
                _currentMode.value = PomodoroMode.FOCUS
                setupTimer(_focusTimeMin.value)
            }
            PomodoroMode.LONG_BREAK -> {
                stopTimer()
            }
        }
    }

    private fun setupTimer(minutes: Int){
        val seconds = minutes * 60
        _totalTime.value = seconds
        _timeLeft.value = seconds
    }

    private fun pauseTimer(){
        _isRunning.value = false
        timerJob?.cancel()
    }
    fun stopTimer(){
        pauseTimer()
        _currentMode.value = PomodoroMode.FOCUS
        _currentSet.value = 1
        setupTimer(_focusTimeMin.value)
    }

    fun updateConfig(workSets: Int, workMin: Int, breakMin: Int, longBreakMin: Int){
        _totalSetsConfig.value = workSets
        _focusTimeMin.value = workMin
        _shortBreakMin.value = breakMin
        _longBreakMin.value = longBreakMin

        if (!_isRunning.value){
            stopTimer()
        }
    }

    // cambiar nombre del set
    fun updatePomodoroName(newName: String){
        if (newName.isNotBlank()){
            _pomodoroName.value = newName.trim()
        }
    }

}