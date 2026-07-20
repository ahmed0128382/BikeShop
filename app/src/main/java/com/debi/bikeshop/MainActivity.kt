package com.debi.bikeshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.debi.bikeshop.core.navigation.BikeShopNavGraph
import com.debi.bikeshop.core.navigation.BottomNavigationBar
import com.debi.bikeshop.core.navigation.Screen
import com.debi.bikeshop.core.ui.theme.BikeShopTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            BikeShopAppContent()
        }
    }
}

@Composable
fun BikeShopAppContent() {
    BikeShopTheme {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        // Determine if bottom bar should show based on active destination route structure
        val showBottomBar = currentRoute in listOf(
            Screen.Home.route,
            Screen.Cart.route,
            Screen.Profile.route
        )

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    BottomNavigationBar(navController = navController)
                }
            }
        ) { innerPadding ->
            BikeShopNavGraph(
                navController = navController,
                modifier = androidx.compose.ui.Modifier.padding(innerPadding)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BikeShopAppPreview() {
    BikeShopAppContent()
}