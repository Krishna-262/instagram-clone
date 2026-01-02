package com.example.instagramclone.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.instagramclone.presentation.login.LoginScreen

@Composable
fun InstagramAppEntryPoint(startDestination: String) {

    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = RootRoute.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(RootRoute.Home.route) {
                        popUpTo(route = RootRoute.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(route = RootRoute.Home.route) {
            MainInstagramScreen(
                onLogout = {
                    navController.navigate(RootRoute.Login.route) {
                        popUpTo(route = RootRoute.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}