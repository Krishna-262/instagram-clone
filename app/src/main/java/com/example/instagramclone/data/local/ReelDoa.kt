package com.example.instagramclone.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.instagramclone.data.model.Reel
import kotlinx.coroutines.flow.Flow

@Dao
interface ReelDoa {
    @Query("SELECT * FROM reels")
    fun getAllReels() : Flow<List<Reel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReels(reels : List<Reel>)

    @Update
    suspend fun updateReel(reel : Reel)
}