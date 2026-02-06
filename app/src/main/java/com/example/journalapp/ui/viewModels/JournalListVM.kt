package com.example.journalapp.ui.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.journalapp.backend.data.repository.JournalRepo
import com.example.journalapp.backend.models.JournalEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class JournalListVM @Inject constructor(
    private val repository: JournalRepo
) : ViewModel() {

    val journalList: StateFlow<List<JournalEntry>> =
        repository.journalList.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )

    fun addEntry(title: String, content: String) {
        viewModelScope.launch {             //<-- this is a coroutine
            repository.addEntry(title , content)
        }
    }

    fun removeEntry(entry: JournalEntry) {
        viewModelScope.launch {
            repository.removeEntry(entry)
        }
    }



   /*fun updateEntry(entry: JournalEntry) {
        repository.updateEntry(entry)
    }*/

    // get, add, update,delete, list<J> // for sccess
    //val journalList by journalVM.journalList.collectAsState()
}