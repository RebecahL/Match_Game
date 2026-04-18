package com.example.matchgame.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun MatchGameApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(
                onStartGame = {
                    navController.navigate("game")
                }
            )
        }

        composable("game") {
            MatchScreen(
                onBackClick = {
                    navController.navigate("welcome")
                },
                onEndGameClick = { score ->
                    navController.navigate("gameover/$score")
                }
            )
        }

        composable(
            route = "gameover/{score}",
            arguments = listOf(
                navArgument("score") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0

            GameOverScreen(
                score = score,
                onBackClick = {
                    navController.navigate("welcome")
                },
                onReplayClick = {
                    navController.navigate("game")
                }
            )
        }
    }
}