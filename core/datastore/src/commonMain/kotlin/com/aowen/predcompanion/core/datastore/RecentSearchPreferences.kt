package com.aowen.predcompanion.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.aowen.predcompanion.core.model.data.RecentSearch
import kotlinx.coroutines.flow.first
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

interface RecentSearchPreferences {
    suspend fun get(): List<RecentSearch>
    suspend fun update(transform: (List<RecentSearch>) -> List<RecentSearch>)
}

class RecentSearchPreferencesImpl(
    private val dataStore: DataStore<Preferences>
) : RecentSearchPreferences {

    override suspend fun get(): List<RecentSearch> = decode(dataStore.data.first())

    override suspend fun update(
        transform: (List<RecentSearch>) -> List<RecentSearch>
    ) {
        dataStore.edit { prefs ->
            prefs[RECENT_SEARCHES_KEY] = json.encodeToString(serializer, transform(decode(prefs)))
        }
    }

    private fun decode(prefs: Preferences): List<RecentSearch> =
        prefs[RECENT_SEARCHES_KEY]?.let { saved ->
            try {
                json.decodeFromString(serializer, saved)
            } catch (e: SerializationException) {
                null
            }
        } ?: emptyList()

    private companion object {
        val RECENT_SEARCHES_KEY = stringPreferencesKey("recent_searches")
        val serializer = ListSerializer(RecentSearch.serializer())
        val json = Json { ignoreUnknownKeys = true }
    }
}
