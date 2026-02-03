package com.example.journalapp.backend.data.repository

import com.example.journalapp.backend.AuthResult
import com.example.journalapp.backend.data.local.UserDao
import com.example.journalapp.backend.models.User
import jakarta.inject.Inject

class AuthMan @Inject constructor(
    private val userDao: UserDao
    //TODO add a session manager
) {

    suspend fun signUp(username: String, password: String) : AuthResult {
        val existingUser = userDao.findByUsername(username)

        if(existingUser != null){
            return AuthResult.Error("User exists")
        }
        userDao.addUser(User(name = username, pass = password))
        return AuthResult.Success
    }

    suspend fun login(username: String, password: String): AuthResult {
        val user = userDao.findByUsername(username)
            ?: return AuthResult.Error("User not found")

        return if (user.pass == password) {
            AuthResult.Success
        } else {
            AuthResult.Error("Wrong password")
        }
    }
}