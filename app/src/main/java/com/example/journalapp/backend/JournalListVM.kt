package com.example.journalapp.backend

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow


class JournalListVM(
    private val repository: JournalRepo
) : ViewModel() {

    val journalList: StateFlow<List<JournalEntry>> =
        repository.journalList

    fun addEntry(entry: JournalEntry) {
        repository.addEntry(entry)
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