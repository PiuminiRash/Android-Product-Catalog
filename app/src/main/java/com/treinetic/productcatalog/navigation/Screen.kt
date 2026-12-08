package com.treinetic.productcatalog.navigation

/** All destinations in the app and their routes. */
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object ProductList : Screen("products")
    data object Favorites : Screen("favorites")
    data object ProductDetail : Screen("products/{productId}") {
        const val ARG_PRODUCT_ID = "productId"

        fun createRoute(productId: Int) = "products/$productId"
    }
}
