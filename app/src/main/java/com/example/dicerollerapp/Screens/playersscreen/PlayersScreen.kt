package com.example.dicerollerapp.Screens.playersscreen

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dicerollerapp.R
import com.example.dicerollerapp.navigation.Routs

@Composable
fun PlayersScreen(navController: NavController) {

    var player1Name by remember { mutableStateOf("") }
    var player2Name by remember { mutableStateOf("") }
    val context = LocalContext.current
    var selectedScore by remember { mutableStateOf(20) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.dice_logo),
            contentDescription = "Dice Image Logo",
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(50.dp))
        Text(
            "Enter Name of players",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = player1Name,
            onValueChange = { if (it.length <= 8) player1Name = it},
            placeholder = {
                Text(
                    "Player 1 Name",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .background(
                    color = Color.Transparent,
                    shape = RoundedCornerShape(10.dp)
                )
                .border(BorderStroke(2.dp, Color.Gray), shape = RoundedCornerShape(4.dp)),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.DarkGray,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
        )
        OutlinedTextField(
            value = player2Name,
            onValueChange = { if (it.length <= 8) player2Name = it },
            placeholder = {
                Text(
                    "Player 1 Name",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .background(
                    color = Color.Transparent,
                    shape = RoundedCornerShape(10.dp)
                )
                .border(BorderStroke(2.dp, Color.Gray), shape = RoundedCornerShape(4.dp)),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.DarkGray,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color.Black
            ),
            singleLine = true,
        )
        Spacer(modifier = Modifier.height(10.dp))


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            elevation = CardDefaults.cardElevation(12.dp),
            shape = RoundedCornerShape(8.dp),
        ) {

            Text(
                "Select Score",
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ScoreBox(
                    text = "20",
                    isSelected = selectedScore == 20,
                    onClick = { selectedScore = 20 }
                )
                ScoreBox(
                    text = "50",
                    isSelected = selectedScore == 50,
                    onClick = { selectedScore = 50 }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (player1Name != player2Name){
                    navController.navigate(Routs.DiceGameScreen(player1Name,player2Name,selectedScore))
                }else Toast.makeText(context,"Enter Different Name's",Toast.LENGTH_SHORT).show()

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
                .padding(10.dp),
            enabled = player1Name.isNotEmpty() && player2Name.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White,
                disabledContainerColor = Color.LightGray,
                disabledContentColor = Color.Gray
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                "START GAME",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}