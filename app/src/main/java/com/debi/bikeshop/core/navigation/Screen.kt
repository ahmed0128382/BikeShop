package com.debi.bikeshop.core.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Details : Screen("details")
    data object Cart : Screen("cart")
    data object Profile : Screen("profile")
}