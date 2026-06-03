package com.example.cookieclicker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cookieclicker.screens.CookieGameScreen
import com.example.cookieclicker.screens.CreditsScreen
import com.example.cookieclicker.screens.ScoresScreen
import com.example.cookieclicker.screens.StartScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.START
    ) {
        composable(Routes.START) {
            StartScreen(
                onStartGameClick = {
                    navController.navigate(Routes.GAME)
                },
                onCreditsClick = {
                    navController.navigate(Routes.CREDITS)
                },
                onScoresClick = {
                    navController.navigate(Routes.SCORES)
                }
            )
        }

        composable(Routes.GAME) {
            CookieGameScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.CREDITS) {
            CreditsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.SCORES) {
            ScoresScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}