package com.treinetic.productcatalog.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.treinetic.productcatalog.ui.favorites.FavoritesScreen
import com.treinetic.productcatalog.ui.productdetail.ProductDetailScreen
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
        composable(Screen.ProductList.route) { entry ->
            ProductListScreen(
                onProductClick = { navController.openProduct(entry, it) },
                onFavoritesClick = dropUnlessResumed {
                    navController.navigate(Screen.Favorites.route)
                },
            )
        }
        composable(Screen.Favorites.route) { entry ->
            FavoritesScreen(
                onProductClick = { navController.openProduct(entry, it) },
                onBackClick = dropUnlessResumed { navController.popBackStack() },
            )
        }
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(
                navArgument(Screen.ProductDetail.ARG_PRODUCT_ID) { type = NavType.IntType },
            ),
        ) {
            ProductDetailScreen(onBackClick = dropUnlessResumed { navController.popBackStack() })
        }
    }
}

/** Opens the detail screen, ignoring taps while a transition is already running. */
private fun NavController.openProduct(from: NavBackStackEntry, productId: Int) {
    if (from.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
        navigate(Screen.ProductDetail.createRoute(productId))
    }
}
