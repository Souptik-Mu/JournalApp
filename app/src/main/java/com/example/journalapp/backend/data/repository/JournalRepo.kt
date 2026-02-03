package com.example.journalapp.backend.data.repository

import com.example.journalapp.backend.data.local.JournalDao
import com.example.journalapp.backend.models.JournalEntry
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// It will depend on dao and calls dao
class JournalRepo @Inject constructor(
    private val dao: JournalDao
) {

    val journalList =
        dao.getAll()


    suspend fun addEntry(entry: JournalEntry) {
        dao.insert(entry)
    }

    suspend fun removeEntry(entry: JournalEntry) {
        dao.delete(entry)
    }

    suspend fun updateEntry(entry: JournalEntry) {
        dao.update(entry)
    }
}