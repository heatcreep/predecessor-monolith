package com.aowen.predcompanion.core.datastore.di

import com.aowen.predcompanion.core.datastore.AuthStateDataStore
import com.aowen.predcompanion.core.datastore.RecentSearchPreferences
import com.aowen.predcompanion.core.datastore.RecentSearchPreferencesImpl
import com.aowen.predcompanion.core.datastore.recentSearchDataStore
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.core.datastore.ThemePreferencesImpl
import com.aowen.predcompanion.core.datastore.UserPreferencesManager
import com.aowen.predcompanion.core.datastore.UserPreferencesManagerImpl
import com.aowen.predcompanion.core.datastore.themePreferencesDataStore
import com.aowen.predcompanion.core.datastore.userPreferencesDataStore
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val datastoreModule: Module = module {
    singleOf(::AuthStateDataStore)
    single<UserPreferencesManager> {
        UserPreferencesManagerImpl(androidContext().userPreferencesDataStore)
    }
    single<RecentSearchPreferences> {
        RecentSearchPreferencesImpl(androidContext().recentSearchDataStore)
    }
    single<ThemePreferences> { ThemePreferencesImpl(androidContext().themePreferencesDataStore) }
}
