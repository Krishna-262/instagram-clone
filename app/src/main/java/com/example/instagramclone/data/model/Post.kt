package com.example.instagramclone.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


// for parsing the json api , and storing in room as a table -> "posts"
@Entity(tableName = "posts")
@JsonClass(generateAdapter = true)
data class Post(
    @PrimaryKey
    @Json(name = "post_id") val postId: String,
    @Json(name = "user_name") val userName: String,
    @Json(name = "user_image") val userImage: String,
    @Json(name = "post_image") val postImage: String,
    @Json(name = "like_count") val likeCount: Int,
    @Json(name = "liked_by_user") val likedByUser: Boolean

)


@JsonClass(generateAdapter = true)
data class FeedResponse(
    @Json(name = "feed") val posts : List<Post>
)


@JsonClass(generateAdapter = true)
data class LikeResponse(
    val status: String,
    val message: String,
    val timestamp: String
)