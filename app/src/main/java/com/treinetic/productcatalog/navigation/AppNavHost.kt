package com.treinetic.productcatalog.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.treinetic.productcatalog.ui.productlist.ProductListScreen
import com.treinetic.productcatalog.ui.splash.SplashScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Screen.ProductList.route) {
                        // Back from the list must exit the app, not show the splash again
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
            )
        }
        composable(Screen.ProductList.route) {
            ProductListScreen(onProductClick = {})
        }
    }
}
