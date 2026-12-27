package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.model.data.ItemStat
import com.aowen.predcompanion.core.resources.R
import org.junit.Assert.assertEquals
import org.junit.Test

class ItemStatDrawablesTest {

    @Test
    fun `every item stat maps to its icon`() {
        val expected = mapOf(
            ItemStat.ABILITY_HASTE to R.drawable.ability_haste,
            ItemStat.MAX_HEALTH to R.drawable.max_health,
            ItemStat.MAX_MANA to R.drawable.max_mana,
            ItemStat.HEALTH_REGEN to R.drawable.health_regen,
            ItemStat.MANA_REGEN to R.drawable.mana_regen,
            ItemStat.PHYSICAL_POWER to R.drawable.physical_power,
            ItemStat.MAGICAL_POWER to R.drawable.magical_power,
            ItemStat.ATTACK_SPEED to R.drawable.attack_speed,
            ItemStat.PHYSICAL_ARMOR to R.drawable.physical_armor,
            ItemStat.MAGICAL_ARMOR to R.drawable.magical_armor,
            ItemStat.PHYSICAL_PENETRATION to R.drawable.physical_pen,
            ItemStat.PERCENT_PHYSICAL_PENETRATION to R.drawable.physical_pen,
            ItemStat.MAGICAL_PENETRATION to R.drawable.magical_pen,
            ItemStat.PERCENT_MAGICAL_PENETRATION to R.drawable.magical_pen,
            ItemStat.CRITICAL_CHANCE to R.drawable.critical_chance,
            ItemStat.GOLD_PER_SECOND to R.drawable.gold_per_second,
            ItemStat.TENACITY to R.drawable.tenacity,
            ItemStat.MOVEMENT_SPEED to R.drawable.movement_speed,
            ItemStat.LIFESTEAL to R.drawable.lifesteal,
            ItemStat.MAGICAL_LIFESTEAL to R.drawable.magical_lifesteal,
            ItemStat.OMNIVAMP to R.drawable.omnivamp,
            ItemStat.HEAL_SHIELD_INCREASE to R.drawable.heal_shield_increase,
            ItemStat.UNKNOWN to R.drawable.unknown,
        )

        assertEquals(expected, ItemStat.entries.associateWith { it.iconRes })
    }
}
