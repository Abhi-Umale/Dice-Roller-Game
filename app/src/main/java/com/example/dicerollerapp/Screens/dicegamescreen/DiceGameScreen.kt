package com.example.dicerollerapp.Screens.dicegamescreen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dicerollerapp.navigation.Routs
import kotlinx.coroutines.launch
import java.util.Locale.getDefault

@Composable
fun DiceGameScreen(
    player1Name: String,
    player2Name: String,
    selectedScore: Int,
    navController: NavController
) {

    var player1Score by remember { mutableStateOf(0) }
    var player2Score by remember { mutableStateOf(0) }
    var diceRolled by remember { mutableStateOf(1) }
    var isPlayer1Turn by remember { mutableStateOf(true) }

    //for Coroutine
    var isRolling by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    //animation
    val rotation = remember { Animatable(0f) }



    Scaffold(
        topBar = { DiceScreenTopBar(selectedScore = selectedScore, navController) }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))

            Text(
                "Let's Play",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(25.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(
                        color = Color.Black,
                        shape = RoundedCornerShape(6.dp)
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "${player1Name.uppercase(getDefault())}'s Score: $player1Score",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                )
                Text(
                    "${player2Name.uppercase(getDefault())}'s Score: $player2Score",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            //Dice Images
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                elevation = CardDefaults.cardElevation(12.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(50.dp)
                        .rotate(rotation.value),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    when (diceRolled) {
                        1 -> Dice1Image()
                        2 -> Dice2Image()
                        3 -> Dice3Image()
                        4 -> Dice4Image()
                        5 -> Dice5Image()
                        else -> Dice6Image()
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(       //player 1 Dice Roll Button
                    onClick = {
                        if (!isRolling) {
                            isRolling = true
                            scope.launch {
                                //animation
                                repeat(4) {
                                    diceRolled = (1..6).random()
                                    rotation.snapTo(0f)
                                    rotation.animateTo(360f, tween(500))
                                }

                                diceRolled = (1..6).random()
                                player1Score += diceRolled

                                isRolling = false
                                isPlayer1Turn = false

                                if (diceRolled == 6) isPlayer1Turn = true

                                if (selectedScore == 20) {
                                    if (player1Score >= 20) {
                                        navController.navigate(
                                            Routs.WinnerScreen(player1Name, player1Score, player2Name, selectedScore)
                                        )
                                        return@launch
                                    }
                                } else if (selectedScore == 50) {
                                    if (player1Score >= 50) {
                                        navController.navigate(
                                            Routs.WinnerScreen(player1Name, player1Score, player2Name,selectedScore)
                                        )
                                        return@launch
                                    }
                                }
                            }
                        }
                    },
                    enabled = isPlayer1Turn,
                    modifier = Modifier
                        .weight(1f)
                        .height(66.dp)
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black,
                        disabledContainerColor = Color.LightGray,
                        disabledContentColor = Color.Gray
                    )
                ) {
                    Text("P1 Roll Dice",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    //player2 Dice Roll Button
                    onClick = {
                        if (!isRolling) {
                            isRolling = true
                            scope.launch {
                                //animation
                                repeat(4) {
                                    diceRolled = (1..6).random()
                                    rotation.snapTo(0f)
                                    rotation.animateTo(360f, tween(500))
                                }

                                diceRolled = (1..6).random()
                                player2Score += diceRolled
                                isRolling = false
                                isPlayer1Turn = true

                                if (diceRolled == 6) isPlayer1Turn = false

                                if (selectedScore == 20) {
                                    if (player2Score >= 20) {
                                        navController.navigate(
                                            Routs.WinnerScreen(player2Name, player2Score, player1Name,selectedScore)
                                        )
                                        return@launch
                                    }
                                } else if (selectedScore >= 50) {
                                    if (player2Score == selectedScore) {
                                        navController.navigate(
                                            Routs.WinnerScreen(player2Name, player2Score, player1Name,selectedScore)
                                        )
                                        return@launch
                                    }
                                }
                            }
                        }
                    },
                    enabled = !isPlayer1Turn,
                    modifier = Modifier
                        .weight(1f)
                        .height(65.dp)
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Black,
                        disabledContainerColor = Color.LightGray,
                        disabledContentColor = Color.Gray
                    ),
                ) {
                    Text("P2 Roll Dice",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            } 
        }
    }
}