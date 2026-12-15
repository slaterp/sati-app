
package com.example.satimeditationtimer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {

    var uiState by mutableStateOf(TimerUiState())
        private set

    private var timerJob: Job? = null

    fun selectDuration(minutes: Int) {
        if (uiState.sessionStarted) return

        uiState = uiState.copy(
            selectedMinutes = minutes,
            remainingSeconds = minutes * 60
        )
    }

    fun startOrResume() {
        if (uiState.isRunning) return

        if (uiState.remainingSeconds == 0) {
            uiState = uiState.copy(
                remainingSeconds = uiState.selectedMinutes * 60
            )
        }

        uiState = uiState.copy(
            isRunning = true,
            sessionStarted = true
        )

        startCountdown()
    }

    fun pause() {
        timerJob?.cancel()

        uiState = uiState.copy(
            isRunning = false
        )
    }

    fun reset() {
        timerJob?.cancel()

        uiState = uiState.copy(
            isRunning = false,
            sessionStarted = false,
            remainingSeconds = uiState.selectedMinutes * 60
        )
    }

    private fun startCountdown() {
        timerJob?.cancel()

        timerJob = viewModelScope.launch {
            while (uiState.remainingSeconds > 0) {
                delay(1000L)

                uiState = uiState.copy(
                    remainingSeconds = uiState.remainingSeconds - 1
                )
            }

            uiState = uiState.copy(
                isRunning = false,
                sessionStarted = false
            )
        }
    }
}
