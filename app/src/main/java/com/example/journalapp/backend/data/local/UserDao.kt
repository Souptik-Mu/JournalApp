package com.example.journalapp.backend.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.journalapp.backend.models.User

@Dao
interface UserDao {
    @Insert
    suspend fun addUser(user: User): Long

    @Query("SELECT * FROM user_table WHERE name = :username LIMIT 1")
    suspend fun findByUsername(username: String): User?
}