package com.example.instagramclone.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AddBox
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.instagramclone.presentation.feed.FeedScreen
import com.example.instagramclone.presentation.feed.FeedViewModel
import com.example.instagramclone.ui.reels.ReelsScreen

@Composable
fun MainInstagramScreen(onLogout: () -> Unit) {
    val navController = rememberNavController()

    val navigationItems = listOf(
        BottomNavItem(TabRoute.Feed.route, Icons.Filled.Home, Icons.Outlined.Home, "Home"),
        BottomNavItem(TabRoute.Search.route, Icons.Filled.Search, Icons.Outlined.Search, "Search"),
        BottomNavItem(TabRoute.AddPost.route, Icons.Filled.AddBox, Icons.Outlined.AddBox, "Add"),
        BottomNavItem(TabRoute.Reel.route, Icons.Filled.Movie, Icons.Outlined.Movie, "Reels"),
        BottomNavItem(TabRoute.Profile.route, Icons.Filled.Person, Icons.Outlined.Person, "Profile")
    )


    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 0.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                navigationItems.forEach { item ->
                    val isSelected = currentRoute == item.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label,
                                modifier = Modifier.size(28.dp)
                            )
                        },
                        alwaysShowLabel = false,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            unselectedIconColor = Color.Black,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { innerpadding ->
        NavHost(
            navController = navController,
            startDestination = TabRoute.Feed.route,
            modifier = Modifier.padding(0.dp)
        ) {

            composable(TabRoute.Feed.route) {
                val viewModel = viewModel<FeedViewModel>(factory = FeedViewModel.Factory)
                FeedScreen(
                    onLogout = onLogout,
                    viewModel
                )
            }
            composable(TabRoute.Search.route) {
                Placeholder("Search Screen")
            }
            composable(TabRoute.AddPost.route) {
                Placeholder("Add Post Screen")
            }
            composable(TabRoute.Reel.route) {
                ReelsScreen()
            }
            composable(TabRoute.Profile.route) {
                Placeholder("Profile Screen")
            }
        }
    }
}

@Composable
fun Placeholder(name: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}

