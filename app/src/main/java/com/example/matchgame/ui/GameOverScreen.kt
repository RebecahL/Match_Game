package com.example.matchgame.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.matchgame.theme.DarkPurple
import com.example.matchgame.theme.Pink

@Composable
fun GameOverScreen(
    score: Int,
    onBackClick: () -> Unit,
    onReplayClick: () -> Unit
) {
    val message = when {
        score >= 12 -> "Amazing job!"
        score >= 6 -> "Nice work!"
        score >= 0 -> "Good try!"
        else -> "Keep practicing!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkPurple)
            .padding(WindowInsets.statusBars.asPaddingValues())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkPurple)
                .padding(start = 16.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "←",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.clickable { onBackClick() }
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Game Over",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Final Score",
                color = DarkPurple,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "$score",
                color = DarkPurple,
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Text(
                text = message,
                color = DarkPurple,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Button(
                onClick = onReplayClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Pink,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                Text("Replay Game")
            }

            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = DarkPurple
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Welcome")
            }
        }
    }
}