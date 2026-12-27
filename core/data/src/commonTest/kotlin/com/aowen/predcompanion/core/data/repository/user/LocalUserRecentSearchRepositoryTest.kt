package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.datastore.RecentSearchPreferences
import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.core.model.data.RecentSearch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class LocalUserRecentSearchRepositoryTest {

    private class FakePreferences : RecentSearchPreferences {
        var saved = emptyList<RecentSearch>()
        override suspend fun get() = saved
        override suspend fun update(
            transform: (List<RecentSearch>) -> List<RecentSearch>
        ) {
            saved = transform(saved)
        }
    }

    private val repository = LocalUserRecentSearchRepository(FakePreferences())

    private fun player(id: Int) =
        RecentSearch.Player(PlayerInfo.PlayerDetails(playerId = "$id", playerName = "P$id"))

    private suspend fun ids() = repository.getRecentSearches().map { it.key.substringAfter(':') }

    private suspend fun add(vararg ids: Int) = ids.forEach { repository.addRecentSearch(player(it)) }

    @Test
    fun `the newest search is first`() = runTest {
        add(1, 2)

        assertEquals(listOf("2", "1"), ids())
    }

    @Test
    fun `searching a player again moves them to the top without a duplicate`() = runTest {
        add(1, 2, 1)

        assertEquals(listOf("1", "2"), ids())
    }

    @Test
    fun `only the last ten searches are kept`() = runTest {
        add(*IntArray(12) { it + 1 })

        assertEquals((12 downTo 3).map { "$it" }, ids())
    }

    @Test
    fun `one search can be removed`() = runTest {
        add(1, 2)

        repository.removeRecentSearch(player(2))

        assertEquals(listOf("1"), ids())
    }

    @Test
    fun `all searches can be removed`() = runTest {
        add(1, 2)

        repository.removeAllRecentSearches()

        assertEquals(emptyList(), ids())
    }

    @Test
    fun `different kinds with the same id are kept apart`() = runTest {
        repository.addRecentSearch(player(1))
        repository.addRecentSearch(RecentSearch.Hero("1"))

        assertEquals(listOf("hero:1", "player:1"), repository.getRecentSearches().map { it.key })
    }
}
