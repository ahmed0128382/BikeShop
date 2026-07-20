package com.debi.bikeshop.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.debi.bikeshop.features.cart.presentation.CartScreen
import com.debi.bikeshop.features.details.presentation.ProductDetailsScreen
import com.debi.bikeshop.features.home.presentation.HomeScreen
import com.debi.bikeshop.features.profile.presentation.ProfileScreen
import com.debi.bikeshop.features.splash.presentation.SplashScreen

@Composable
fun BikeShopNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(route = Screen.Splash.route) {
            SplashScreen(
                onInitializationComplete = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.Home.route) {
            HomeScreen(
                onBikeSelect = { bikeId ->
                    navController.navigate("${Screen.Details.route}/$bikeId")
                }
            )
        }

        composable(
            route = "${Screen.Details.route}/{bikeId}",
            arguments = listOf(navArgument("bikeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bikeId = backStackEntry.arguments?.getString("bikeId").orEmpty()
            ProductDetailsScreen(
                bikeId = bikeId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = Screen.Cart.route) {
            CartScreen()
        }

        composable(route = Screen.Profile.route) {
            ProfileScreen()
        }
    }
}