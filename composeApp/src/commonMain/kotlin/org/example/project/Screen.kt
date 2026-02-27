package org.example.project

sealed class Screen {
    object Login : Screen()
    object Otp : Screen()
    object Home : Screen()
}