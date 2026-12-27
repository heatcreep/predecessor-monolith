package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.network.apollo.fragment.HeroFragment
import com.aowen.predcompanion.core.network.apollo.fragment.MatchPlayerFragment
import com.aowen.predcompanion.core.network.apollo.fragment.PlayerFragment
import com.aowen.predcompanion.core.network.apollo.type.MatchPlayerTeam
import kotlin.test.Test
import kotlin.test.assertEquals

class MatchPlayerPerMinuteTest {

    private val player = MatchPlayerFragment(
        player = MatchPlayerFragment.Player(
            __typename = "Player",
            playerFragment = PlayerFragment(
                id = "player", name = "name", favRole = null, ratings = emptyList(),
                favHero = null, generalStatistic = null, heroStatistics = null,
            ),
        ),
        hero = MatchPlayerFragment.Hero(
            __typename = "Hero",
            heroFragment = HeroFragment(id = "1", name = "hero", generalStatistic = null, data = null),
        ),
        inventoryItemData = null,
        team = MatchPlayerTeam.DAWN,
        role = null,
        kills = 0, deaths = 0, assists = 0,
        minionsKilled = 90,
        laneMinionsKilled = 0, neutralMinionsKilled = 0,
        neutralMinionsTeamJungle = 0, neutralMinionsEnemyJungle = 0,
        largestKillingSpree = 0, multiKill = 0,
        totalDamageDealt = 0, physicalDamageDealt = 0, magicalDamageDealt = 0, trueDamageDealt = 0,
        largestCriticalStrike = null,
        heroDamage = 0, physicalDamageDealtToHeroes = 0, magicalDamageDealtToHeroes = 0,
        trueDamageDealtToHeroes = 0,
        totalDamageDealtToStructures = 0, totalDamageDealtToObjectives = 0,
        totalDamageTaken = 0, physicalDamageTaken = 0, magicalDamageTaken = 0, trueDamageTaken = 0,
        heroDamageTaken = 0, physicalDamageTakenFromHeroes = 0, magicalDamageTakenFromHeroes = 0,
        trueDamageTakenFromHeroes = 0,
        totalDamageMitigated = 0, totalHealingDone = 0, itemHealingDone = null,
        crestHealingDone = null, utilityHealingDone = null, totalShieldingReceived = null,
        wardsPlaced = 0, wardsDestroyed = 0,
        gold = 12_000,
        goldSpent = 0,
        rating = null,
        perkData = null,
    )

    @Test
    fun `per minute values use the match length given in seconds`() {
        val details = player.asMatchPlayerDetails(duration = 1_800)!!

        assertEquals(3f, details.minionsKilledPerMin)
        assertEquals(400f, details.goldEarnedPerMin)
    }

    @Test
    fun `per minute values are zero without a match length`() {
        val details = player.asMatchPlayerDetails(duration = 0)!!

        assertEquals(0f, details.minionsKilledPerMin)
        assertEquals(0f, details.goldEarnedPerMin)
    }
}
