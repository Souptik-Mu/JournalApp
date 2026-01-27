package com.example.journalapp.backend

object AuthMan {
    val users = mutableListOf<User>()  // not completed, temp

    fun signUp(username: String, password: String) : AuthResult{
        if(users.any{ it.name == username}){
            return AuthResult.Error("User exists")
        }
        users.add(User(username, password))
        return AuthResult.Success
    }

    fun login(username: String, password: String): AuthResult {
        val user = users.find { it.name == username }

        return when {
            user == null ->
                AuthResult.Error("User not found")

            user.pass != password ->
                AuthResult.Error("Wrong password")

            else ->
                AuthResult.Success
        }
    }
}