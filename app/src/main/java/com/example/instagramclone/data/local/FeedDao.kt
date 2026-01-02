package com.example.instagramclone.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.instagramclone.data.model.Post
import kotlinx.coroutines.flow.Flow

@Dao
interface FeedDao {
    @Query("SELECT * FROM posts")
    fun getAllPosts(): Flow<List<Post>>

    // fetching from api -> saving into the room
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts : List<Post>)

    // for updating the post -> for liking the post , disliking it
    @Update
    suspend fun updatePost(post: Post)

    @Query("SELECT * FROM posts WHERE postId = :id")
    suspend fun getPostByID(id: String): Post?
}
