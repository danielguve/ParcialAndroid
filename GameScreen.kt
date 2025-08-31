package com.example.wordleapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.math.max

private val words = listOf(
    "ROBOT","LIGHT","WORLD","SMART","PIXEL","PLANT","NIGHT","CLOUD","BRAIN","GREEN"
)

@Composable
fun GameScreen(navController: NavController) {
    val secret = remember { words.random() }
    var guesses by remember { mutableStateOf(mutableListOf<String>()) }
    var current by remember { mutableStateOf("") }
    var seconds by remember { mutableStateOf(0) }
    var running by remember { mutableStateOf(true) }
    var win by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    var playerName by remember { mutableStateOf("") }

    // Cronómetro
    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            seconds++
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("WORDLE", style = MaterialTheme.typography.h5, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Tiempo: ${seconds}s", style = MaterialTheme.typography.body1)

        Spacer(Modifier.height(16.dp))

        // 6 filas
        for (i in 0 until 6) {
            val guess = guesses.getOrNull(i) ?: ""
            WordRow(guess, secret)
            Spacer(Modifier.height(6.dp))
        }

        Spacer(Modifier.height(16.dp))

        BasicTextField(
            value = current,
            onValueChange = { if (it.length <= 5) current = it.uppercase() },
            singleLine = true,
            modifier = Modifier
                .width(220.dp)
                .background(Color(0xFF222222))
                .padding(12.dp)
        )

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                enabled = current.length == 5 && guesses.size < 6 && !win,
                onClick = {
                    guesses.add(current)
                    if (current == secret) {
                        running = false
                        win = true
                        showDialog = true
                    } else if (guesses.size == 6) {
                        running = false
                    }
                    current = ""
                }
            ) { Text("Enviar") }

            OutlinedButton(onClick = { navController.navigate("home") }) {
                Text("Salir")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (win) {
            Text("¡Ganaste! La palabra era $secret", color = Color(0xFF3DDC84))
        } else if (!running && guesses.size == 6 && guesses.lastOrNull() != secret) {
            Text("Fin del juego. La palabra era $secret", color = Color.Red)
        }
    }

    // Dialog de guardar score
    if (showDialog) {
        val attempts = guesses.size
        val score = computeScore(seconds, attempts)
        AlertDialog(
            onDismissRequest = { },
            title = { Text("¡Victoria!") },
            text = {
                Column {
                    Text("Tiempo: ${seconds}s • Intentos: $attempts")
                    Text("Puntaje: $score")
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { playerName = it },
                        label = { Text("Tu nombre") }
                    )
                }
            },
            confirmButton = {
                Button(
                    enabled = playerName.isNotBlank(),
                    onClick = {
                        LeaderboardData.scores += ScoreEntry(
                            playerName = playerName,
                            score = score,
                            timeSec = seconds,
                            attempts = attempts
                        )
                        showDialog = false
                        navController.navigate("leaderboard")
                    }
                ) { Text("Guardar") }
            }
        )
    }
}

@Composable
fun WordRow(text: String, secret: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (i in 0 until 5) {
            val ch = text.getOrNull(i)?.toString() ?: ""
            val bg = when {
                ch.isEmpty() -> Color(0xFF111111)
                i < text.length && ch[0] == secret[i] -> Color(0xFF2E7D32)
                ch.isNotEmpty() && secret.contains(ch) -> Color(0xFFF9A825)
                else -> Color(0xFF424242)
            }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .border(1.dp, Color.DarkGray)
                    .background(bg),
                contentAlignment = Alignment.Center
            ) {
                Text(ch, color = Color.White, textAlign = TextAlign.Center)
            }
        }
    }
}

fun computeScore(timeSec: Int, attempts: Int): Int {
    val base = 1000
    val timePenalty = timeSec * 10
    val attemptPenalty = (attempts - 1) * 50
    return max(0, base - timePenalty - attemptPenalty)
}
