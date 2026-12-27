package com.aowen.predcompanion.core.database.di

import androidx.room.RoomDatabase
import com.aowen.predcompanion.core.database.MonolithDatabase
import org.koin.core.scope.Scope
import org.koin.dsl.module

internal const val DATABASE_NAME = "monolith-database"

internal expect fun Scope.monolithDatabaseBuilder(): RoomDatabase.Builder<MonolithDatabase>

val databaseModule = module {
    single<MonolithDatabase> {
        monolithDatabaseBuilder()
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }
    single { get<MonolithDatabase>().currentUserDao() }
}
