package com.example.journalapp.backend.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.journalapp.backend.models.JournalEntry
import com.example.journalapp.backend.models.User

@Database(
    entities = [JournalEntry::class, User::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverters::class)
abstract class JournalDatabase : RoomDatabase() {
    abstract fun journalDao(): JournalDao
    abstract fun userDao(): UserDao
}