package com.example.instagramclone.data.api

import com.example.instagramclone.data.model.ReelResponse
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST

interface ReelApi {

    // get the list of the reels
    @GET("reels")
    suspend fun getReels(): ReelResponse

    @POST("like")
    suspend fun likeReel(@Body body: ReelLikeRequest): Response<Unit>

    @DELETE("dislike")
    suspend fun dislikeReel(): Response<Unit>
}

@JsonClass(generateAdapter = true)
data class ReelLikeRequest(
    @Json(name = "like") val like: Boolean,
    @Json(name = "reels_id") val reelId: String
)