package com.app.antitheft.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.antitheft.presentation.screens.main.screen.MainScreen
 import com.app.antitheft.presentation.screens.splash.screen.SplashScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash.route
    ) {

        composable(Routes.Splash.route) {
            SplashScreen(
                navController
            )
        }

        composable(Routes.Main.route) {
            MainScreen()
        }
    }
}