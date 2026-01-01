package com.example.dicerollerapp.Screens.dicegamescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dicerollerapp.navigation.Routs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiceScreenTopBar(selectedScore: Int, navController: NavController) {

    TopAppBar(
        title = {
            Column() {
                Text(
                    "Dice Rolling Game",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("$selectedScore \t Points",
                    textAlign = TextAlign.Start,
                    color = Color.Black,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
            }
        },
        actions = {
            Button(
                onClick = {
                    navController.navigate(Routs.PlayersScreen)
                },
                modifier = Modifier.padding(10.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            ) {
                Text(
                    "New Game",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )

}