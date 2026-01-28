package com.example.journalapp.backend
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class JournalRepo @Inject constructor() {

    private val _journalList =
        MutableStateFlow<List<JournalEntry>>(emptyList())

    val journalList: StateFlow<List<JournalEntry>> =
        _journalList.asStateFlow()

    fun addEntry(entry: JournalEntry) {
        _journalList.value += entry
    }

    fun removeEntry(entry: JournalEntry) {
        _journalList.value -= entry
    }

    /*fun updateEntry(updated: JournalEntry) {
        _journalList.value = _journalList.value.map {
            if (it.id == updated.id) updated else it
        }
    }*/
}
