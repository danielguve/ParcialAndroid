package com.example.wordleapp

data class ScoreEntry(
    val playerName: String,
    val score: Int,
    val timeSec: Int,
    val attempts: Int
)
