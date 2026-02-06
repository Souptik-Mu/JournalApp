package com.example.journalapp.backend

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class SessionMan @Inject constructor(
    @ApplicationContext context: Context
) {

    private val sharedPref = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    fun saveUser(userId : Long){
        sharedPref.edit { putLong("userId", userId) }
    }
    fun getUserId(): Long? {
        val user = sharedPref.getLong("userId",-1)
        if(user == -1L)
            return null
        return user
    }

    fun removeUser(){
        sharedPref.edit { remove("userId") }

    }
    fun clear(){
        sharedPref.edit { clear() }
    }

}