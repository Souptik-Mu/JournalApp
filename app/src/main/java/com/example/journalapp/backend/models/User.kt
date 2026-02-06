package com.example.journalapp.backend.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true)
    val uId: Long =0,
    val name :String,
    val pass :String    //use hash later
)// user data
