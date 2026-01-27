package com.example.journalapp.backend

import java.time.LocalDate

data class JournalEntry(
    val id :Long,
    val title : String,
    val content : String,
    val date: LocalDate
)
