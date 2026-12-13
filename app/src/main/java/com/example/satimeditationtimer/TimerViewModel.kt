package com.example.satimeditationtimer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TimerViewModel : ViewModel() {

    var uiState by mutableStateOf(TimerUiState())
        private set

    fun selectDuration(minutes: Int) {
        if (uiState.sessionStarted) return

        uiState = uiState.copy(
            selectedMinutes = minutes,
            remainingSeconds = minutes * 60
        )
    }

    fun reset() {
        uiState = uiState.copy(
            isRunning = false,
            sessionStarted = false,
            remainingSeconds = uiState.selectedMinutes * 60
        )
    }
}