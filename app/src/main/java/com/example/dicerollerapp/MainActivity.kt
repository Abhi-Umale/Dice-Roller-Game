package com.example.dicerollerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.dicerollerapp.Screens.dicegamescreen.DiceGameScreen
import com.example.dicerollerapp.Screens.playersscreen.PlayersScreen
import com.example.dicerollerapp.Screens.winnerscreen.WinnerScreen
import com.example.dicerollerapp.navigation.Routs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = Routs.PlayersScreen
            ) {

                composable<Routs.PlayersScreen>{
                    PlayersScreen(navController)
                }

                composable<Routs.DiceGameScreen> {backStackEntry ->
                    val args = backStackEntry.toRoute<Routs.DiceGameScreen>()
                    DiceGameScreen(
                        player1Name = args.player1Name,
                        player2Name = args.player2Name,
                        selectedScore = args.selectedScore,
                        navController
                    )
                }

                composable<Routs.WinnerScreen> {backStackEntry ->
                    val args = backStackEntry.toRoute<Routs.WinnerScreen>()
                    WinnerScreen(
                        winnerName = args.winnerName,
                        score = args.score,
                        navController,
                        player2Name = args.player2Name,
                        selectedScore = args.selectedScore
                    )

                }
            }

        }
    }
}