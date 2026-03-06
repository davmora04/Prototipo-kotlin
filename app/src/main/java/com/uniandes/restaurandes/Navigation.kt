package com.uniandes.restaurandes

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object HomeFiltered : Screen("home/{filter}") {
        fun createRoute(filter: String) = "home/$filter"
    }
    object RestaurantDetail : Screen("restaurant/{restaurantId}") {
        fun createRoute(restaurantId: Int) = "restaurant/$restaurantId"
    }
    object RestaurantReviews : Screen("reviews/{restaurantId}") {
        fun createRoute(restaurantId: Int) = "reviews/$restaurantId"
    }
    object Search : Screen("search")
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
    object Map : Screen("map")
    object Comparison : Screen("comparison")
}
