package com.aowen.predcompanion.core.testing.fakes.repository

import com.aowen.predcompanion.core.data.repository.user.UserRecentSearchRepository
import com.aowen.predcompanion.core.model.data.RecentSearch

class FakeUserRecentSearchRepository : UserRecentSearchRepository {

    val recentSearches = mutableListOf<RecentSearch>()

    override suspend fun getRecentSearches(): List<RecentSearch> = recentSearches.toList()

    override suspend fun addRecentSearch(search: RecentSearch) {
        recentSearches.removeAll { it.key == search.key }
        recentSearches.add(0, search)
    }

    override suspend fun removeRecentSearch(search: RecentSearch) {
        recentSearches.removeAll { it.key == search.key }
    }

    override suspend fun removeAllRecentSearches() {
        recentSearches.clear()
    }
}
