package com.example.cookieclicker.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cookieclicker.data.createDatabase

@Composable
fun ScoresScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    val database = remember {
        createDatabase(context)
    }

    val scores = database.scoreDao().getAllScores()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Sačuvani rezultati")

            Spacer(modifier = Modifier.weight(1f))

            Button(onClick = onBackClick) {
                Text("Nazad")
            }
        }

        if (scores.isEmpty()) {
            Text(
                text = "Nema sačuvanih rezultata.",
                modifier = Modifier.padding(top = 24.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.padding(top = 16.dp)
            ) {
                items(scores) { score ->
                    ScoreCard(score = score.score)
                }
            }
        }
    }
}

@Composable
fun ScoreCard(
    score: Long
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Score: $score")
        }
    }
}