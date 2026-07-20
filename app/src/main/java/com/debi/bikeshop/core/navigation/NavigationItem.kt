package com.debi.bikeshop.core.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import com.debi.bikeshop.core.ui.theme.BikeIcons

sealed class NavigationItem(
    val screen: Screen,
    val title: String,
    val icon: ImageVector
) {
    data object Home : NavigationItem(Screen.Home, "Home", BikeIcons.Home)
    data object Cart : NavigationItem(Screen.Cart, "Cart", BikeIcons.ShoppingCart)
    data object Profile : NavigationItem(Screen.Profile, "Profile", BikeIcons.Person)

    companion object {
        val items = listOf(Home, Cart, Profile)
    }
}