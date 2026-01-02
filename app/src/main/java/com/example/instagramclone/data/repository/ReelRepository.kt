package com.example.instagramclone.data.repository

import android.util.Log
import com.example.instagramclone.data.api.ReelApi
import com.example.instagramclone.data.api.ReelLikeRequest
import com.example.instagramclone.data.local.ReelDoa
import com.example.instagramclone.data.model.Reel
import kotlinx.coroutines.flow.Flow

class ReelRepository(
    private val api: ReelApi,
    private val dao: ReelDoa
) {
    val reels: Flow<List<Reel>> = dao.getAllReels()

    suspend fun refreshReel() {
        try {
            val response = api.getReels()
            dao.insertReels(response.reels)
        } catch (e: Exception) {
            // log the error , but do not crash , ui will continue to show the data if available
            Log.e("ReelRepository", "Error refreshing Reels: ${e.message}")
            // now throwing the error , for eg -> showing snackbar no internet connection=
            throw e
        }
    }

    suspend fun toggleLike(reel: Reel) {
        val newLikedState = !reel.isLiked
        val newLikedCount = if (newLikedState) reel.likeCount + 1 else reel.likeCount

        val updatedReel = reel.copy(likeCount = newLikedCount, isLiked = newLikedState)
        dao.updateReel(updatedReel)

        try {
            val body = ReelLikeRequest(like = true, reelId = reel.reelId)
            if (newLikedState) {
                api.likeReel(body)
            } else api.dislikeReel()
        } catch (e: Exception) {
            dao.updateReel(reel)
            throw e
        }

    }
}