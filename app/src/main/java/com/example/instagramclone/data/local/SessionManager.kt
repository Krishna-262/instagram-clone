package com.example.instagramclone.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SessionManager (context : Context){
    private var prefs : SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    fun saveLoginState(isLoggedIn : Boolean){
        prefs.edit {
            putBoolean(KEY_IS_LOGGED_IN,isLoggedIn)
        }
    }

    fun isLoggedIn() : Boolean {
        // default value is set to false --> if no value is found for the key
        return prefs.getBoolean(KEY_IS_LOGGED_IN,false)
    }
}