package com.example.journalapp.backend

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class JournalListVM @Inject constructor(
    private val repository: JournalRepo
) : ViewModel() {

    val journalList: StateFlow<List<JournalEntry>> =
        repository.journalList

    fun addEntry(entry: JournalEntry) {
        Log.d("JournalListVM", "VM hash: ${this.hashCode()}")
        Log.d("JournalListVM", "Entry : $entry")
        repository.addEntry(entry)
        Log.d("JournalListVM", "Entry added")
        Log.d("JournalListVM", "List : ${journalList.value}")
    }

    fun removeEntry(entry: JournalEntry) {
        repository.removeEntry(entry)
    }

   /*fun updateEntry(entry: JournalEntry) {
        repository.updateEntry(entry)
    }*/

    // get, add, update,delete, list<J> // for sccess
    //val journalList by journalVM.journalList.collectAsState()
}