package com.aowen.predcompanion.core.datastore

import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.core.model.data.RecentSearch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class RecentSearchPreferencesTest {

    private val store = InMemoryPreferences()
    private val searches = listOf(
        RecentSearch.Player(PlayerInfo.PlayerDetails(playerId = "1", playerName = "Player", rank = 3)),
        RecentSearch.Hero("2"),
        RecentSearch.Item("item"),
        RecentSearch.Build(buildId = "3", title = "Title", author = "Author", heroId = 4, role = HeroRole.Support),
    )

    @Test
    fun `saved searches can be read back later`() = runTest {
        RecentSearchPreferencesImpl(store).update { searches }

        assertEquals(searches, RecentSearchPreferencesImpl(store).get())
    }

    @Test
    fun `unreadable saved data is treated as empty`() = runTest {
        store.edit { it[stringPreferencesKey("recent_searches")] = "not json" }

        assertEquals(emptyList(), RecentSearchPreferencesImpl(store).get())
    }
}
