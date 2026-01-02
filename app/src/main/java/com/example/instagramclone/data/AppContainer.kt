package com.example.instagramclone.data

import com.example.instagramclone.data.api.FeedApi
import com.example.instagramclone.data.api.ReelApi
import com.example.instagramclone.utils.Constants
import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object AppContainer {
    private val moshi = Moshi.Builder().
        add(com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()


    val feedApi : FeedApi = retrofit.create(FeedApi::class.java)
    val reelApi : ReelApi = retrofit.create(ReelApi::class.java)
}