package com.example.wordleapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("WORDLE", style = MaterialTheme.typography.h3)
        Spacer(Modifier.height(16.dp))
        Text(
            "Adivina la palabra de 5 letras en 6 intentos.\n" +
                    "Los colores indican qué tan cerca estás.",
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = { navController.navigate("game") }) { Text("¡Jugar!") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = { navController.navigate("leaderboard") }) { Text("Leaderboard") }
    }
}
