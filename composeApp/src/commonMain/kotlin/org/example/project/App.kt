package org.example.project

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

//@Composable
//fun App() {
//    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }
//
//    when (currentScreen) {
//
//        Screen.Login -> LoginScreen(
//            onLoginClick = {
//                currentScreen = Screen.Otp
//            }
//        )
//
//        Screen.Otp -> OtpScreen(
//            onVerifyClick = {
//                currentScreen = Screen.Home
//            }
//        )
//
//        Screen.Home -> HomeScreen()
//    }
//
//
//    var selectedRoute by remember { mutableStateOf("home") }
//
//    Box(modifier = Modifier.fillMaxSize()) {
//
//        // ── Page content fills remaining space above nav bar ────────
//        Column(modifier = Modifier.fillMaxSize()) {
//
//            Box(modifier = Modifier.weight(1f)) {
//                when (selectedRoute) {
//                    "home"     -> HomeScreen()
//                    "search"   -> SearchScreen()
//                    "cart"     -> CartScreen()
//                    "wishlist" -> WishlistScreen()
//                    "profile"  -> ProfileScreen()
//                }
//            }
//
//            // ── Bottom Nav Bar ──────────────────────────────────────
//            BottomNavBar(
//                items = bottomNavItems,
//                selectedRoute = selectedRoute,
//                onItemClick = { route -> selectedRoute = route }
//            )
//        }
//    }
//}




@Composable
fun App() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }

    when (currentScreen) {
        Screen.Login -> LoginScreen(
            onLoginClick = { currentScreen = Screen.Otp }
        )

        Screen.Otp -> OtpScreen(
            onVerifyClick = { currentScreen = Screen.Home }
        )

        Screen.Home -> MainScreen()
    }
}

@Composable
fun MainScreen() {
    var selectedRoute by remember { mutableStateOf("home") }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {

            Box(modifier = Modifier.weight(1f)) {
                when (selectedRoute) {
                    "home"     -> HomeScreen()
                    "search"   -> SearchScreen()
                    "cart"     -> CartScreen()
                    "wishlist" -> WishlistScreen()
                    "profile"  -> ProfileScreen()
                }
            }

            BottomNavBar(
                items = bottomNavItems,
                selectedRoute = selectedRoute,
                onItemClick = { route -> selectedRoute = route }
            )
        }
    }
}