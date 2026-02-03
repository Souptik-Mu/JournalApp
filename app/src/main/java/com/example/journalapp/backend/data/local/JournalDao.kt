package com.example.journalapp.backend.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.journalapp.backend.models.JournalEntry
import kotlinx.coroutines.flow.Flow

/*
* Dao: Data Access object
* helps on CRUD [Create ,Read, Update, Delete] operations
* also helps execute sql
*
*/
@Dao
interface JournalDao {
    @Query("SELECT * FROM journal_table")
    fun getAll() : Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_table WHERE userId = :userId")
    fun getEntriesForUser(userId: Long): Flow<List<JournalEntry>>

// suspend cause these can be slow so has to be called in coroutine
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: JournalEntry)

    @Delete
    suspend fun delete(entry: JournalEntry)

    @Update
    suspend fun update(entry: JournalEntry)
}