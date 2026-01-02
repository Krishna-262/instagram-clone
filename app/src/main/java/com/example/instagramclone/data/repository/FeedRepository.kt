package com.example.instagramclone.data.repository

import android.util.Log
import com.example.instagramclone.data.api.FeedApi
import com.example.instagramclone.data.api.LikeRequest
import com.example.instagramclone.data.local.FeedDao
import com.example.instagramclone.data.model.Post
import kotlinx.coroutines.flow.Flow

class FeedRepository(
    private val api: FeedApi,
    private val dao: FeedDao
) {

    val posts: Flow<List<Post>> = dao.getAllPosts()

    suspend fun refreshFeed() {
        try {
            val response = api.getFeed()
            dao.insertPosts(response.posts)
        } catch (e: Exception) {
            // log the error , but do not crash , ui will continue to show the data if available
            Log.e("FeedRepository", "Error refreshing feed: ${e.message}")
            throw e
        }
    }

    // handles the likes
    suspend fun toggleLike(post: Post){
        val newLikedState = !post.likedByUser
        val newLikedCount = if (newLikedState) post.likeCount + 1 else post.likeCount - 1

        // update dp immediately so UI feels instant
        val updatedPost = post.copy(likeCount = newLikedCount, likedByUser = newLikedState)
        dao.updatePost(updatedPost)

        // api call to update the post
        try {
            val body = LikeRequest(like = newLikedState, postId = post.postId)

            if (newLikedState) {
                val response = api.likePost(body)
                if (response.isSuccessful) {
                    val data = response.body()
                    Log.e("ReelApi", "Status: ${data?.status}")
                    Log.e("ReelApi", "Message: ${data?.message}")
                } else {
                    Log.e("ReelApi", "Error: ${response.errorBody()?.string()}")
                }
            } else {
                api.dislikePost()
            }
        } catch (e: Exception) {
            // if api call fails
            dao.updatePost(post)
            throw e
        }

    }
}