package com.example.instagramclone.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "reels")
@JsonClass(generateAdapter = true)
data class Reel(
    @PrimaryKey @Json(name = "reel_id") val reelId: String,
    @Json(name = "user_name") val userName: String,
    @Json(name = "user_image") val userImage: String,
    @Json(name = "reel_video") val reelUrl: String,
    @Json(name = "like_count") val likeCount: Int,
    @Json(name = "liked_by_user") val isLiked: Boolean
)

@JsonClass(generateAdapter = true)
data class ReelResponse(
    @Json(name = "reels") val reels: List<Reel>
)