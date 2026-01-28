package com.example.journalapp.backend

//import androidx.room.vo.Entity
import java.time.LocalDate

//TODO: Add room here
//@Entity(tableName = "journal_table")
data class JournalEntry(
    //@PrimaryKey(autoGenerate = true)
    val id :Long = 0,
    val title : String,
    val content : String,
    val date: LocalDate
)
