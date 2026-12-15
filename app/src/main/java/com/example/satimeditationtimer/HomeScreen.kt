package com.example.satimeditationtimer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.satimeditationtimer.ui.theme.SatiMeditationTimerTheme

@Composable
fun HomeScreen(
    uiState: TimerUiState,
    onDurationSelected: (Int) -> Unit,
    onStartOrResume: () -> Unit,
    onPause: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Sati",
            fontSize = 36.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Meditation Timer",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = formatTime(uiState.remainingSeconds),
            fontSize = 56.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(1, 5, 10, 20).forEach { minutes ->
                OutlinedButton(
                    enabled = !uiState.sessionStarted,
                    onClick = {
                        onDurationSelected(minutes)
                    }
                ) {
                    Text("${minutes}m")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (uiState.isRunning) {
                    onPause()
                } else {
                    onStartOrResume()
                }
            }
        ) {
            Text(
                when {
                    uiState.isRunning -> "Pause"
                    uiState.sessionStarted -> "Resume"
                    else -> "Start Meditation"
                }
            )
        }

        OutlinedButton(
            enabled = uiState.sessionStarted,
            onClick = onReset
        ) {
            Text("Reset")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SatiMeditationTimerTheme {
        HomeScreen(
            uiState = TimerUiState(),
            onDurationSelected = {},
            onStartOrResume = {},
            onPause = {},
            onReset = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PausedSessionPreview() {
    SatiMeditationTimerTheme {
        HomeScreen(
            uiState = TimerUiState(selectedMinutes = 20,
                                    remainingSeconds = (12 * 60) + 45,
                                    isRunning = false,
                                    sessionStarted = true),
            onDurationSelected = {},
            onStartOrResume = {},
            onPause = {},
            onReset = {}
        )
    }
}
