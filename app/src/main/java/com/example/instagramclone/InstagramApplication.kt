package com.example.instagramclone

import android.app.Application
import com.example.instagramclone.data.AppContainer
import com.example.instagramclone.data.local.AppDatabase
import com.example.instagramclone.data.repository.FeedRepository
import com.example.instagramclone.data.repository.ReelRepository

class InstagramApplication : Application() {

    private val database by lazy { AppDatabase.getDatabase(this) }

    private val feedApi by lazy { AppContainer.feedApi }
    private val reelApi by lazy { AppContainer.reelApi }

    // this will be exposed to the viewmodel
    val feedRepository by lazy { FeedRepository(feedApi, database.feedDao()) }
    val reelRepository by lazy { ReelRepository(reelApi,database.reelDao()) }
}