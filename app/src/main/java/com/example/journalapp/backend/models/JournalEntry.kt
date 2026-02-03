package com.example.journalapp.backend.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "journal_table",
    foreignKeys = [ForeignKey(
        entity = User::class,
        parentColumns = ["uId"],
        childColumns = ["userId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class JournalEntry(
    @PrimaryKey(autoGenerate = true)
    val id :Long = 0,
    val userId : Long,      // fk to User
    val title : String,
    val content : String,
    val date: LocalDate
)
