package com.aowen.predcompanion.core.data.repository.heroes

import com.aowen.predcompanion.core.model.data.HeroDetails
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class HeroStatisticsTest {

    private fun hero(id: String, played: Int, winRate: Float = 0.5f, banned: Int = 0) = HeroDetails(
        id = id,
        generalStatistic = HeroDetails.HeroGeneralStatistic(winRate = winRate, matchesPlayed = played, matchesBanned = banned),
    )

    // 20 picks at ten heroes a match is two matches
    private val heroes = listOf(hero("a", 2, winRate = 1f), hero("b", 1)) +
        (1..17).map { hero("other$it", 1) }

    @Test
    fun `pick rate is the share of matches the hero was in`() {
        val stats = heroes.toHeroStatistics().associateBy { it.heroId }

        assertEquals(1f, stats.getValue("a").pickRate)
        assertEquals(0.5f, stats.getValue("b").pickRate)
        assertEquals(1f, stats.getValue("a").winRate)
    }

    @Test
    fun `ban rate is the share of matches the hero was banned from`() {
        // The API counts each ban once for every role, so 5 is one ban
        val banned = listOf(hero("a", 0, banned = 5)) + (1..20).map { hero("other$it", 1) }

        assertEquals(0.5f, banned.toHeroStatistics().first { it.heroId == "a" }.banRate)
    }

    @Test
    fun `with no matches every rate is zero`() {
        val stats = listOf(hero("a", 0, winRate = 0f)).toHeroStatistics().single()

        assertEquals(0f, stats.pickRate)
        assertEquals(0f, stats.winRate)
        assertEquals(0f, stats.banRate)
    }

    @Test
    fun `each rate shows how it moved since the previous patch`() {
        // Same picks in all, so only hero a's own numbers move
        val now = listOf(hero("a", 2, winRate = 0.6f, banned = 5), hero("b", 18))
        val before = listOf(hero("a", 1, winRate = 0.5f, banned = 10), hero("b", 19))

        val change = now.toHeroStatistics(previous = before.associateBy { it.id }).first().change!!

        assertEquals(0.1f, change.winRate, 0.0001f)
        assertEquals(0.5f, change.pickRate, 0.0001f)
        assertEquals(-0.5f, change.banRate, 0.0001f)
    }

    @Test
    fun `a hero not played in the previous patch has no change`() {
        val now = listOf(hero("a", 2), hero("b", 18))
        val before = listOf(hero("a", 0), hero("b", 20))

        assertNull(now.toHeroStatistics(previous = before.associateBy { it.id }).first().change)
    }
}
