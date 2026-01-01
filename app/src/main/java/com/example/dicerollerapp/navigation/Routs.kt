package com.example.dicerollerapp.navigation

import android.media.JetPlayer
import kotlinx.serialization.Serializable

@Serializable
sealed class Routs {

    @Serializable
    object PlayersScreen : Routs()

    @Serializable
    data class DiceGameScreen(
        val player1Name: String,
        val player2Name: String,
        val selectedScore: Int
    ) : Routs()

    @Serializable
    data class WinnerScreen(
        val winnerName: String,
        val score: Int,
        val player2Name: String,
        val selectedScore: Int
    ): Routs()

}