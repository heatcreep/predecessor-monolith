package com.aowen.predcompanion.core.model.data

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlayerInfoTest {

    @Test
    fun `console players are detected from the generated name`() {
        assertTrue(PlayerInfo.PlayerDetails(playerName = "\uD83C\uDFAE user-123").isConsolePlayer)
        assertFalse(PlayerInfo.PlayerDetails(playerName = "user-123").isConsolePlayer)
    }

    @Test
    fun `survives a serialization round trip`() {
        val info = PlayerInfo(
            playerDetails = PlayerInfo.PlayerDetails(playerId = "1", playerName = "Player"),
            playerStats = PlayerInfo.PlayerStats(averageKda = listOf("1", "2", "3")),
        )

        assertEquals(info, Json.decodeFromString<PlayerInfo>(Json.encodeToString(info)))
    }
}
