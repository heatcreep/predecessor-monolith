package com.aowen.predcompanion.core.datastore.di

import com.aowen.predcompanion.core.datastore.AuthStateDataStore
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.core.datastore.ThemePreferencesImpl
import com.aowen.predcompanion.core.datastore.UserPreferencesManager
import com.aowen.predcompanion.core.datastore.UserPreferencesManagerImpl
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val datastoreModule = module {
    singleOf(::AuthStateDataStore)
    single<UserPreferencesManager> { UserPreferencesManagerImpl(androidContext()) }
    single<ThemePreferences> { ThemePreferencesImpl(androidContext()) }
}
