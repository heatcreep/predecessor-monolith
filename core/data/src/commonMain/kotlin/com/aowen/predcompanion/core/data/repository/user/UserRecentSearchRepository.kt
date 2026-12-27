package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.model.data.RecentSearch

interface UserRecentSearchRepository {

    suspend fun getRecentSearches(): List<RecentSearch>
    suspend fun addRecentSearch(search: RecentSearch)
    suspend fun removeRecentSearch(search: RecentSearch)

    suspend fun removeAllRecentSearches()
}
