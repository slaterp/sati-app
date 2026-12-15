package com.example.satimeditationtimer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TimerRoute(
    modifier: Modifier = Modifier,
    timerViewModel: TimerViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState = timerViewModel.uiState

    LaunchedEffect(uiState.remainingSeconds) {
        if (uiState.remainingSeconds == 0) {
            playBell(context)
        }
    }

    HomeScreen(
        modifier = modifier,
        uiState = uiState,
        onDurationSelected = timerViewModel::selectDuration,
        onStartOrResume = {
            if (!timerViewModel.uiState.sessionStarted) {
                playBell(context)
            }

            timerViewModel.startOrResume()
        },
        onPause = timerViewModel::pause,
        onReset = timerViewModel::reset
    )
}