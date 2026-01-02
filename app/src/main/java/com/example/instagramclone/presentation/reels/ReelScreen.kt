package com.example.instagramclone.ui.reels

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.instagramclone.data.model.Reel
import com.example.instagramclone.presentation.reels.VideoPlayer

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ReelsScreen(
    viewModel: ReelsViewModel = viewModel(factory = ReelsViewModel.Factory)
) {
    val reels by viewModel.reels.collectAsState()

    // Pager State
    val pagerState = rememberPagerState(pageCount = { reels.size })

    // The main container background should be black so it looks okay while loading
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        if (reels.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = Color.White)
        } else {
            // VerticalPager fills the whole screen
            VerticalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                // Render the Reel Item
                val reel = reels[page]
                ReelItem(
                    reel = reel,
                    isPlaying = (page == pagerState.currentPage), // Only play if visible
                    onLikeClick = { viewModel.toggleLike(reel) }
                )
            }
        }
    }
}

@Composable
fun ReelItem(reel: Reel, isPlaying: Boolean, onLikeClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        // --- Layer 1: Video ---
        // This must fill the entire screen, drawing behind system bars.
        VideoPlayer(
            videoUrl = reel.reelUrl,
            isPlaying = isPlaying,
            modifier = Modifier.fillMaxSize()
            // Note: Your VideoPlayer implementation needs to use ContentScale.Crop
            // to ensure it fills the screen without borders, like a real Reel.
        )

        // Optional: Add a subtle gradient shadow at the bottom so white text
        // is readable even on bright videos.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                    )
                )
        )

        // --- Layer 2: Overlays (User Info & Buttons) ---
        // CRITICAL: This Box handles the window insets so controls aren't hidden
        Box(
            modifier = Modifier
                .fillMaxSize()
                // This applies padding equal to status bars and navigation bars
                .windowInsetsPadding(WindowInsets.systemBars)
        ) {
            // Bottom Left: User Info
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 16.dp, vertical = 20.dp)
            ) {
                // User Name with slightly bolder text
                Text(
                    text = "@${reel.userName}",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                // Audio/Description info
                Text(
                    text = "Original Audio", // Assuming reel has description field
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }

            // Bottom Right: Side Actions (Like, Comment, Share)
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    // Add padding so it's not right against the edge
                    .padding(end = 16.dp, bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                // Space out items if you add more buttons later (comment, share)
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = onLikeClick) {
                        Icon(
                            imageVector = if (reel.isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Like",
                            tint = if (reel.isLiked) Color.Red else Color.White,
                            // Make icon slightly larger for reels style
                            modifier = Modifier.size(35.dp)
                        )
                    }
                    // Text directly below the icon
                    Text(
                        text = "${reel.likeCount}",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Medium
                    )
                }
                // You would add Comment and Share buttons here in the future
            }
        }
    }
}