package com.example.journalapp.backend

import android.content.Context
import androidx.room.Room
import com.example.journalapp.backend.data.local.JournalDao
import com.example.journalapp.backend.data.local.JournalDatabase
import com.example.journalapp.backend.data.local.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ) : JournalDatabase = Room.databaseBuilder(
        context,
        JournalDatabase::class.java,
        "journal_database"
    )
        //.fallbackToDestructiveMigration(true)
        .build()

    @Provides
    @Singleton
    fun provideJournalDao(db: JournalDatabase): JournalDao =
        db.journalDao()

    @Provides
    @Singleton
    fun provideUserDao(db: JournalDatabase): UserDao =
        db.userDao()
}