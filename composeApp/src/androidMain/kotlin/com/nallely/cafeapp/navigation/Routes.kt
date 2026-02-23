package com.nallely.cafeapp.navigation

sealed class Routes(val route: String) {

    object Welcome : Routes("welcome")
    object Register : Routes("register")
    object Login : Routes("login")
    object Recover : Routes("recover")
    object Home : Routes("home")
}