package com.example.serenefocus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {
    // valores por defecto
    private val focusTimeMin = 1;
    private val shortBreakMin = 5;
    private val longBreakMin = 30
    private val totalSets = 4
    // hilo de ejecucion del reloj
    private var timerJob: Job? = null

    private val _timeLeft = MutableStateFlow(focusTimeMin * 60)
    private val _currentSet = MutableStateFlow(1)
    private val _isRunning = MutableStateFlow(false)
    private val _totalTime = MutableStateFlow(focusTimeMin * 60)

    val timeLeft: StateFlow<Int> = _timeLeft.asStateFlow()
    val currentSet: StateFlow<Int> = _currentSet.asStateFlow()
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()
    val totalTime: StateFlow<Int> = _totalTime.asStateFlow()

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
            while (_isRunning.value && _timeLeft.value > 0){
                delay(1000L)
                _timeLeft.value -= 1
            }
            if (_timeLeft.value == 0){
                _isRunning.value = false
                _currentSet.value++
            }
        }
    }

    private fun pauseTimer(){
        _isRunning.value = false
        timerJob?.cancel()
    }
    fun stopTimer(){
        pauseTimer()
        _timeLeft.value = focusTimeMin * 60
        _totalTime.value = focusTimeMin *60
        _currentSet.value = 1
    }
}