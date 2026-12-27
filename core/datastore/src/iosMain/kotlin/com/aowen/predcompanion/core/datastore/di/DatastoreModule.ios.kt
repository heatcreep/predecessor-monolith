package com.aowen.predcompanion.core.datastore.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.aowen.predcompanion.core.datastore.RecentSearchPreferences
import com.aowen.predcompanion.core.datastore.RecentSearchPreferencesImpl
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.core.datastore.ThemePreferencesImpl
import com.aowen.predcompanion.core.datastore.UserPreferencesManager
import com.aowen.predcompanion.core.datastore.UserPreferencesManagerImpl
import kotlinx.cinterop.ExperimentalForeignApi
import okio.Path.Companion.toPath
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual val datastoreModule: Module = module {
    single<UserPreferencesManager> {
        UserPreferencesManagerImpl(createPreferences("user_preferences"))
    }
    single<RecentSearchPreferences> {
        RecentSearchPreferencesImpl(createPreferences("recent_searches"))
    }
    single<ThemePreferences> { ThemePreferencesImpl(createPreferences("theme_preferences")) }
}

@OptIn(ExperimentalForeignApi::class)
private fun createPreferences(name: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath {
        val documents = NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = true,
            error = null,
        )
        "${requireNotNull(documents?.path)}/$name.preferences_pb".toPath()
    }
