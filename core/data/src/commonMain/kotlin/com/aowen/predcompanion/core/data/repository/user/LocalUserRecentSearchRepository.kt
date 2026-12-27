package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.datastore.RecentSearchPreferences
import com.aowen.predcompanion.core.model.data.RecentSearch

private const val MAX_RECENT_SEARCHES = 10

/** Keeps the things most recently opened from search on this device, newest first. */
class LocalUserRecentSearchRepository(
    private val preferences: RecentSearchPreferences
) : UserRecentSearchRepository {

    override suspend fun getRecentSearches(): List<RecentSearch> = preferences.get()

    override suspend fun addRecentSearch(search: RecentSearch) {
        preferences.update { saved ->
            val others = saved.filterNot { it.key == search.key }
            (listOf(search) + others).take(MAX_RECENT_SEARCHES)
        }
    }

    override suspend fun removeRecentSearch(search: RecentSearch) {
        preferences.update { saved -> saved.filterNot { it.key == search.key } }
    }

    override suspend fun removeAllRecentSearches() {
        preferences.update { emptyList() }
    }
}
