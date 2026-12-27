package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.model.data.HeroDetails
import org.junit.Assert.assertEquals
import org.junit.Test

class HeroBaseStatsMappingTest {

    @Test
    fun `base stats keep their displayed text through the entity round trip`() {
        val hero = HeroDetails(
            baseStats = HeroDetails.HeroBaseStats(
                maxHealth = listOf(600.0, 712.5),
                attackSpeed = listOf(0.85),
            )
        )

        val restored = hero.asEntity().asHeroDetails().baseStats

        assertEquals(listOf("600.0", "712.5"), restored.maxHealth.map { it.toString() })
        assertEquals(listOf("0.85"), restored.attackSpeed.map { it.toString() })
    }
}
