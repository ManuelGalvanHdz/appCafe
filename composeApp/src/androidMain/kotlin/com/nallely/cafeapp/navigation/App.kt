package com.nallely.cafeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.nallely.cafeapp.ui.screens.*

@Composable
fun App() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Welcome.route
    ) {

        // Welcome Screen
        composable(Routes.Welcome.route) {

            WelcomeScreen(

                onLoginClick = {
                    navController.navigate(Routes.Login.route)
                },

                onRegisterClick = {
                    navController.navigate(Routes.Register.route)
                },

                onForgotPasswordClick = {
                    navController.navigate(Routes.Recover.route)
                }

            )

        }

        // Login Screen
        composable(Routes.Login.route) {

            LoginScreen(

                onLogin = { correo, password ->

                    // Ir al menú y eliminar historial
                    navController.navigate(Routes.Home.route) {

                        popUpTo(Routes.Welcome.route) {
                            inclusive = true
                        }

                    }

                },

                onBackClick = {
                    navController.popBackStack()
                }

            )

        }

        // Register Screen
        composable(Routes.Register.route) {

            RegisterScreen(

                onRegister = { nombre, correo, password ->

                    navController.navigate(Routes.Home.route) {

                        popUpTo(Routes.Welcome.route) {
                            inclusive = true
                        }

                    }

                },

                onBackClick = {
                    navController.popBackStack()
                }

            )

        }

        // Home / Menu Screen
        composable(Routes.Home.route) {

            MenuScreen()

        }

    }

}