package com.example.instagramclone.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.instagramclone.data.model.Post
import com.example.instagramclone.data.model.Reel

@Database(
    entities = [Post::class, Reel::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun feedDao(): FeedDao
    abstract fun reelDao(): ReelDoa

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    sql = """
                        CREATE TABLE IF NOT EXISTS reels (
                        reelId TEXT NOT NULL,
                        userName TEXT NOT NULL,
                        userImage TEXT NOT NULL,
                        reelUrl TEXT NOT NULL,
                        likeCount INTEGER NOT NULL,
                        isLiked INTEGER NOT NULL,
                        PRIMARY KEY(reelId)
                        )
                     """
                )
            }
        }


        fun getDatabase(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    klass = AppDatabase::class.java,
                    name = "instagram_clone_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
    }
}

