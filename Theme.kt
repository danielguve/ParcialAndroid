package com.example.wordleapp

import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkPalette = darkColors(
    primary = Color(0xFF3DDC84),
    primaryVariant = Color(0xFF2E7D32),
    secondary = Color(0xFF90CAF9)
)

@Composable
fun WordleAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = DarkPalette,
        content = content
    )
}
