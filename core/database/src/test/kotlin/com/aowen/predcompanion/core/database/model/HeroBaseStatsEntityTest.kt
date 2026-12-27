package com.aowen.predcompanion.core.database.model

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class HeroBaseStatsEntityTest {

    @Test
    fun `decodes stats saved as strings by earlier app versions`() {
        val saved = """{"maxHealth":["600.0","712.5"],"attackSpeed":["0.85"]}"""

        val stats = Json.decodeFromString(HeroBaseStatsEntity.serializer(), saved)

        assertEquals(listOf(600.0, 712.5), stats.maxHealth)
        assertEquals(listOf(0.85), stats.attackSpeed)
    }
}
