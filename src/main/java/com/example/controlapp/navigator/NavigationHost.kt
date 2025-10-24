package com.example.controlapp.navigator

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.controlapp.screens.HomeScreen
import com.example.controlapp.screens.LoginScreen
import com.example.controlapp.screens.ReviewDataScreen
import com.example.controlapp.screens.SendDataScreen

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val REVIEW = "review"
    const val SEND = "send"
}

@Composable
fun NavigationHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) { LoginScreen(navController) }
        composable(Routes.HOME) { HomeScreen(navController) }
        composable(Routes.REVIEW) { ReviewDataScreen(navController) }
        composable(Routes.SEND) { SendDataScreen(navController) }
    }
}