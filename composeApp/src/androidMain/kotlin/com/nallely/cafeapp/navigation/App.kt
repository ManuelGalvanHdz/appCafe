package com.nallely.cafeapp.navigation
import com.nallely.cafeapp.features.auth.screens.RegisterScreen
import com.nallely.cafeapp.features.auth.screens.WelcomeScreen
import com.nallely.cafeapp.features.auth.screens.LoginScreen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
@Composable
fun App() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(
                onLoginClick = {
                    navController.navigate("login")
                },
                onRegisterClick = {
                    navController.navigate("register")
                },
                onForgotPasswordClick = {}
            )
        }

        composable("login") {
            LoginScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = "register") {
            RegisterScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLoginClick = {
                    navController.navigate("login")
                }
            )
        }
    }
}