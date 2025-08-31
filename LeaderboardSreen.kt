package com.example.wordleapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LeaderboardScreen(navController: NavController) {
    val entries = LeaderboardData.scores.sortedByDescending { it.score }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Leaderboard", style = MaterialTheme.typography.h5)
            Button(onClick = { navController.navigate("game") }) { Text("Jugar otra vez") }
        }

        Spacer(Modifier.height(12.dp))

        if (entries.isEmpty()) {
            Text("Aún no hay puntuaciones. Juega una partida.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                itemsIndexed(entries) { index, e ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${index + 1}. ${e.playerName}")
                        Text("Score: ${e.score} • ${e.timeSec}s • ${e.attempts} intentos")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.navigate("home") }) { Text("Inicio") }
    }
}
