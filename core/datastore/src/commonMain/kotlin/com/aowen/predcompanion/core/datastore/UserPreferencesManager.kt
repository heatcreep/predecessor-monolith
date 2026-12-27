package com.aowen.predcompanion.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.aowen.predcompanion.core.model.ui.theme.Console
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


interface UserPreferencesManager {
    val console: Flow<Console>
    val hasSkippedOnboarding: Flow<Boolean>
    suspend fun saveConsole(console: Console)
    suspend fun setSkippedOnboarding()
}

class UserPreferencesManagerImpl(private val dataStore: DataStore<Preferences>) : UserPreferencesManager {

    companion object {
        private val CONSOLE_KEY = stringPreferencesKey("console")
        private val SKIPPED_ONBOARDING_KEY = stringPreferencesKey("skipped_onboarding")
    }

    override val console: Flow<Console> = dataStore.data
        .map { prefs ->
            prefs[CONSOLE_KEY]?.let { Console.valueOf(it) } ?: Console.PC
        }

    override val hasSkippedOnboarding: Flow<Boolean> = dataStore.data
        .map { prefs ->
            prefs[SKIPPED_ONBOARDING_KEY]?.let { it.toBoolean() } ?: false
        }

    override suspend fun saveConsole(console: Console) {
        dataStore.edit { prefs ->
            prefs[CONSOLE_KEY] = console.name
        }
    }

    override suspend fun setSkippedOnboarding() {
        dataStore.edit { prefs ->
            prefs[SKIPPED_ONBOARDING_KEY] = true.toString()
        }
    }
}