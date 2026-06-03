package com.example.cookieclicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.cookieclicker.navigation.AppNavigation
import com.example.cookieclicker.ui.theme.CookieClickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CookieClickerTheme {
                AppNavigation()
            }
        }
    }
}