package com.aowen.predcompanion.core.database.di

import androidx.room.Room
import androidx.room.RoomDatabase
import com.aowen.predcompanion.core.database.MonolithDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.scope.Scope

internal actual fun Scope.monolithDatabaseBuilder(): RoomDatabase.Builder<MonolithDatabase> =
    Room.databaseBuilder(androidContext(), MonolithDatabase::class.java, DATABASE_NAME)
