package com.example.journalapp.backend.data.repository

import com.example.journalapp.backend.SessionMan
import com.example.journalapp.backend.data.local.JournalDao
import com.example.journalapp.backend.models.JournalEntry
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import java.time.LocalDate

// It will depend on dao and calls dao
class JournalRepo @Inject constructor(
    private val dao: JournalDao,
    private val session: SessionMan
) {

    val journalList: Flow<List<JournalEntry>> =
        flow {
            val userId = session.getUserId()
            if (userId == null) {
                emit(emptyList())
            } else {
                emitAll(dao.getEntriesForUser(userId))
            }
        }

    suspend fun addEntry(title: String, content: String) {
        val userId = session.getUserId()
            ?: throw IllegalStateException("Not logged in")
        dao.insert(JournalEntry(
            userId = userId,
            title = title,
            content = content,
            date = LocalDate.now()
        ))
    }

    suspend fun removeEntry(entry: JournalEntry) {
        dao.delete(entry)
    }

    suspend fun updateEntry(entry: JournalEntry) {
        dao.update(entry)
    }
}