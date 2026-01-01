package com.example.dicerollerapp.Screens.winnerscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dicerollerapp.R
import com.example.dicerollerapp.navigation.Routs
import java.util.Locale.getDefault

@Composable
fun WinnerScreen(
    winnerName: String,
    score: Int,
    navController: NavController,
    player2Name: String,
    selectedScore : Int
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(100.dp))
        Image(
            painter = painterResource(R.drawable.winner_trophy),
            contentDescription = "Winner Trophy",
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
        Text(
            "Congratulation !",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "${winnerName.uppercase(getDefault())} Won The Game !",
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Winner core: $score",
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(50.dp))
        Button(
            onClick = {
                navController
                    .navigate(
                        Routs.DiceGameScreen(
                            player1Name = winnerName,
                            player2Name = player2Name,
                            selectedScore = selectedScore
                        )
                    )
            },
            modifier = Modifier
                .height(70.dp)
                .padding(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White,
                disabledContainerColor = Color.LightGray,
                disabledContentColor = Color.Gray
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                "PLAY AGAIN",
                modifier = Modifier
                    .fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Button(
            onClick = {
                navController.navigate(Routs.PlayersScreen)
            },
            modifier = Modifier
                .height(70.dp)
                .padding(8.dp)
                .clip(RoundedCornerShape(10.dp)),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White,
                disabledContainerColor = Color.LightGray,
                disabledContentColor = Color.Gray
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                "START NEW GAME",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

}