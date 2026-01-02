package com.example.instagramclone.presentation.navigation

import androidx.compose.ui.graphics.vector.ImageVector


sealed class RootRoute(val route: String) {
    data object Login : RootRoute(route = "login_screen")

    data object Home : RootRoute(route = "home_screen")
}

sealed class TabRoute(val route: String) {
    data object Feed : TabRoute(route = "feed_screen")
    data object Reel : TabRoute(route = "reel_screen")
    data object Search : TabRoute(route = "search_screen")
    data object Profile : TabRoute(route = "profile_screen")
    data object AddPost : TabRoute("add_post_screen")
}

// defining the bottom navigation items
data class BottomNavItem(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val label: String
)