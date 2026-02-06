package com.example.journalapp.backend.data.repository

import android.os.Debug
import android.util.Log
import com.example.journalapp.backend.AuthResult
import com.example.journalapp.backend.SessionMan
import com.example.journalapp.backend.data.local.UserDao
import com.example.journalapp.backend.models.User
import jakarta.inject.Inject

class AuthMan @Inject constructor(
    private val userDao: UserDao,
    private val session: SessionMan
) {

    suspend fun signUp(username: String, password: String) : AuthResult {
        Log.d("Auth","AAA")
        val existingUser = userDao.findByUsername(username)
        Log.d("Auth","AAAAAAAAA"+existingUser.toString())

        if(existingUser != null){
            return AuthResult.Error("User exists")
        }
        Log.d("Auth","user added")
        val id = userDao.addUser(User(name = username, pass = password))
        session.saveUser(id)
        Log.d("Auth","user added Done")
        return AuthResult.Success
    }

    suspend fun login(username: String, password: String): AuthResult {
        session.clear()
        val user = userDao.findByUsername(username)
            ?: return AuthResult.Error("User not found")

        return if (user.pass == password) {
            session.saveUser(userDao.findByUsername(username)!!.uId)
            AuthResult.Success
        } else {
            AuthResult.Error("Wrong password")
        }
    }

    fun logout() {
        session.removeUser()
    }
}