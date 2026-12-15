package com.example.satimeditationtimer

data class TimerUiState (
    val selectedMinutes: Int = 20,
    val remainingSeconds: Int = 20 * 60,
    val isRunning: Boolean = false,
    val sessionStarted: Boolean = false
)