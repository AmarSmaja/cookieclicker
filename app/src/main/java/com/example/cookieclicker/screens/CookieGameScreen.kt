package com.example.cookieclicker.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cookieclicker.R
import com.example.cookieclicker.components.UpgradeItem
import com.example.cookieclicker.data.Score
import com.example.cookieclicker.data.createDatabase
import kotlin.math.ceil

@Composable
fun CookieGameScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    val database = remember {
        createDatabase(context)
    }

    // ===== GAME STATE =====
    var cookies by rememberSaveable { mutableStateOf(0L) }

    var totalCookiesEarned by rememberSaveable { mutableStateOf(0L) }

    var cursorCount by rememberSaveable { mutableStateOf(0) }
    var cursorPrice by rememberSaveable { mutableStateOf(10.0) }

    var nenaCount by rememberSaveable { mutableStateOf(0) }
    var nenaPrice by rememberSaveable { mutableStateOf(100.0) }

    var factoryCount by rememberSaveable { mutableStateOf(0) }
    var factoryPrice by rememberSaveable { mutableStateOf(1000.0) }

    fun clickCookie() {
        var base = 1L

        base += cursorCount * 1
        base += nenaCount * 10
        base *= (1L + factoryCount)

        cookies += base
        totalCookiesEarned += base
    }

    fun saveScore() {
        database.scoreDao().insertScore(
            Score(score = totalCookiesEarned)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ===== TOP TEXT =====
        Text(text = "Keksi: $cookies", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Text(text = "Ukupno osvojeno: $totalCookiesEarned", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(20.dp))

        // ===== BIG COOKIE =====
        Image(
            painter = painterResource(id = R.drawable.cookie),
            contentDescription = "Keks",
            modifier = Modifier
                .size(220.dp)
                .clickable {
                    clickCookie()
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ===== SHOP =====
        UpgradeItem(
            image = R.drawable.cursor,
            title = "Kursor",
            description = "+1 cookie per click",
            count = cursorCount,
            price = cursorPrice,
            canBuy = cookies >= cursorPrice.toLong(),
            onBuy = {
                if (cookies >= cursorPrice.toLong()) {
                    cookies -= cursorPrice.toLong()
                    cursorCount++
                    cursorPrice = ceil(cursorPrice * 1.10)
                }
            }
        )

        UpgradeItem(
            image = R.drawable.nena,
            title = "Nena",
            description = "+10 cookies per click",
            count = nenaCount,
            price = nenaPrice,
            canBuy = cookies >= nenaPrice.toLong(),
            onBuy = {
                if (cookies >= nenaPrice.toLong()) {
                    cookies -= nenaPrice.toLong()
                    nenaCount++
                    nenaPrice = ceil(nenaPrice * 1.10)
                }
            }
        )

        UpgradeItem(
            image = R.drawable.tvornica,
            title = "Tvornica",
            description = "Doubles cookies per click",
            count = factoryCount,
            price = factoryPrice,
            canBuy = cookies >= factoryPrice.toLong(),
            onBuy = {
                if (cookies >= factoryPrice.toLong()) {
                    cookies -= factoryPrice.toLong()
                    factoryCount++
                    factoryPrice = ceil(factoryPrice * 1.10)
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                saveScore()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sačuvaj rezultat")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) {
            Text("Nazad")
        }
    }
}