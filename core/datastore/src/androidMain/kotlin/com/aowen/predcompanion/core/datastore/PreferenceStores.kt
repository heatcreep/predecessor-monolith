package com.aowen.predcompanion.core.datastore

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

// These names are the files on existing installs
internal val Context.themePreferencesDataStore by preferencesDataStore(name = "theme_preferences")
internal val Context.userPreferencesDataStore by preferencesDataStore(name = "user_preferences")
internal val Context.recentSearchDataStore by preferencesDataStore(name = "recent_searches")
