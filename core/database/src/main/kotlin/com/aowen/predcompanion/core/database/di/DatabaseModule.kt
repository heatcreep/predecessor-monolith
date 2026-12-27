package com.aowen.predcompanion.core.database.di

import androidx.room.Room
import com.aowen.predcompanion.core.database.MonolithDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(androidContext(), MonolithDatabase::class.java, "monolith-database")
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }
    single { get<MonolithDatabase>().currentUserDao() }
}
