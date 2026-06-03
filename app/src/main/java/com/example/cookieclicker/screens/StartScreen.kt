package com.example.cookieclicker.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartScreen(
    onStartGameClick: () -> Unit,
    onCreditsClick: () -> Unit,
    onScoresClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onStartGameClick,
            modifier = Modifier
                .width(250.dp)
                .height(80.dp)
        ) {
            Text("Start Game")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onScoresClick,
            modifier = Modifier
                .width(250.dp)
                .height(80.dp)
        ) {
            Text("Rezultati")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onCreditsClick,
            modifier = Modifier
                .width(250.dp)
                .height(80.dp)
        ) {
            Text("Credits")
        }
    }
}