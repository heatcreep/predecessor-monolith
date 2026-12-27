package com.aowen.predcompanion.core.model.data

import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerHeroStatisticsTest {

    private fun stats(matchCount: Int, kills: Int, deaths: Int = 0, assists: Int = 0) =
        PlayerHeroStatistics("1", "Hero", matchCount, 0, kills, deaths, assists)

    @Test
    fun `averages are shown with one decimal`() {
        val stats = stats(matchCount = 3, kills = 15, deaths = 7, assists = 0)

        assertEquals("5.0", stats.averageKillsAsString)
        assertEquals("2.3", stats.averageDeathsAsString)
        assertEquals("0.0", stats.averageAssistsAsString)
    }

    @Test
    fun `halves round up`() {
        assertEquals("0.3", stats(matchCount = 4, kills = 1).averageKillsAsString)
        assertEquals("2.8", stats(matchCount = 4, kills = 11).averageKillsAsString)
    }

    @Test
    fun `no matches played does not crash`() {
        assertEquals("NaN", stats(matchCount = 0, kills = 0).averageKillsAsString)
        assertEquals("Infinity", stats(matchCount = 0, kills = 1).averageKillsAsString)
    }
}
