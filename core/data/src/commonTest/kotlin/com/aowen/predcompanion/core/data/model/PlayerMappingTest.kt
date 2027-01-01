package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.network.apollo.fragment.HeroFragment
import com.aowen.predcompanion.core.network.apollo.fragment.PlayerFragment
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PlayerMappingTest {

    private fun played(heroId: String, matches: Int) = PlayerFragment.Result1(
        hero = PlayerFragment.Hero("Hero", HeroFragment(heroId, heroId, null, null)),
        matchesPlayed = matches,
        matchesWon = 0,
        totalKills = 0,
        totalDeaths = 0,
        totalAssists = 0,
    )

    private fun player(vararg heroes: PlayerFragment.Result1) = PlayerFragment(
        id = "p1",
        name = "Player",
        favRole = null,
        ratings = emptyList(),
        generalStatistic = null,
        heroStatistics = PlayerFragment.HeroStatistics(heroes.toList()),
    )

    @Test
    fun `the favorite hero is the most played one`() {
        val fragment = player(played("iggy", 1), played("narbash", 3), played("dekker", 2))

        assertEquals("narbash", fragment.favoriteHeroFragment()?.id)
    }

    @Test
    fun `a player with no counted matches has no favorite hero`() {
        assertNull(player().favoriteHeroFragment())
    }

    @Test
    fun `a player with no counted matches has no win rate`() {
        assertEquals("-", player().asPlayer().winRate)
    }
}
