package com.example.instagramclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.instagramclone.data.local.SessionManager
import com.example.instagramclone.presentation.navigation.InstagramAppEntryPoint
import com.example.instagramclone.presentation.navigation.RootRoute
import com.example.instagramclone.ui.theme.InstagramCloneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val sessionManager = SessionManager(this)
        val startRoute = if (sessionManager.isLoggedIn()) {
            RootRoute.Home.route
        } else RootRoute.Login.route

        setContent {
            InstagramCloneTheme {
                InstagramAppEntryPoint(startDestination = startRoute)
            }
        }
    }
}