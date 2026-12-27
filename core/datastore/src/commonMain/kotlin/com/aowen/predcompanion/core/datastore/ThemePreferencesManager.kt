package com.aowen.predcompanion.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

enum class Theme {
    SYSTEM,
    LIGHT,
    DARK
}

interface ThemePreferences {
    val theme: Flow<Theme>
    suspend fun saveTheme(theme: Theme)
}

class ThemePreferencesImpl(private val dataStore: DataStore<Preferences>) : ThemePreferences {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme")
    }

    override val theme: Flow<Theme> = dataStore.data
        .map { prefs ->
            prefs[THEME_KEY]?.let { Theme.valueOf(it) } ?: Theme.SYSTEM
        }

    override suspend fun saveTheme(theme: Theme) {
        dataStore.edit { prefs ->
            prefs[THEME_KEY] = theme.name
        }
    }
}