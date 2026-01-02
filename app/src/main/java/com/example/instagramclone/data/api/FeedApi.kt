package com.example.instagramclone.data.api

import com.example.instagramclone.data.model.FeedResponse
import com.example.instagramclone.data.model.LikeResponse
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST

interface FeedApi {
    // get the list of the Post
    @GET("feed")
    suspend fun getFeed(): FeedResponse

    @POST("like")
    suspend fun likePost(@Body body: LikeRequest): Response<LikeResponse>

    @DELETE("dislike")
    suspend fun dislikePost(): Response<LikeResponse>

}
@JsonClass(generateAdapter = true)
data class LikeRequest(
    @Json(name = "like") val like: Boolean,
    @Json(name = "post_id") val postId: String
)