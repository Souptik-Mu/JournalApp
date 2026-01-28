package com.example.journalapp.backend

sealed class LiveScreen(val route : String) {
    object Welcome : LiveScreen("welcome")
    object Login : LiveScreen("login")
    object Signup : LiveScreen("signup")
    object Home : LiveScreen("home")
    object Journal : LiveScreen("home/journal")
    object Profile : LiveScreen("home/profile")
}