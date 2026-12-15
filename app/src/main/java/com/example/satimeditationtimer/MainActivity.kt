
package com.example.satimeditationtimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.satimeditationtimer.ui.theme.SatiMeditationTimerTheme
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.delay
import android.content.Context
import android.media.MediaPlayer
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SatiMeditationTimerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    timerViewModel: TimerViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState = timerViewModel.uiState

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Title
        Text(
            text = "Sati",
            fontSize = 36.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Subtitle
        Text(
            text = "Meditation Timer",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Timer text
        Text(
            text = formatTime(uiState.remainingSeconds),
            fontSize = 56.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Duration selection
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(5, 10, 20, 30).forEach { minutes ->
                OutlinedButton(
                    enabled = !uiState.sessionStarted,
                    onClick = {
                        timerViewModel.selectDuration(minutes)
                    }
                ) {
                    Text("${minutes}m")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Start/Pause/Resume button
        Button(
            onClick = {
                if (uiState.isRunning) {
                    timerViewModel.pause()
                } else {
                    if (!uiState.sessionStarted) {
                        playBell(context)
                    }

                    timerViewModel.startOrResume()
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

        // Reset button
        OutlinedButton(
            enabled = uiState.sessionStarted,
            onClick = {
                timerViewModel.reset()
            }
        ) {
            Text("Reset")
        }

        // Play finishing bell
        LaunchedEffect(uiState.remainingSeconds) {
            if (uiState.remainingSeconds == 0) {
                playBell(context)
            }
        }
    }
}

fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val remainingSeconds = seconds % 60

    return "%02d:%02d".format(minutes, remainingSeconds)
}


fun playBell(context: Context) {
    val player = MediaPlayer.create(
        context,
        R.raw.meditation_bell
    ) ?: return

    player.setOnCompletionListener {
        it.release()
    }

    player.start()
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SatiMeditationTimerTheme {
        HomeScreen()
    }
}