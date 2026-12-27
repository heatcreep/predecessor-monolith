package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.ability_haste
import com.aowen.predcompanion.core.resources.attack_speed
import com.aowen.predcompanion.core.resources.critical_chance
import com.aowen.predcompanion.core.resources.gold_per_second
import com.aowen.predcompanion.core.resources.heal_shield_increase
import com.aowen.predcompanion.core.resources.health_regen
import com.aowen.predcompanion.core.resources.lifesteal
import com.aowen.predcompanion.core.resources.magical_armor
import com.aowen.predcompanion.core.resources.magical_lifesteal
import com.aowen.predcompanion.core.resources.magical_pen
import com.aowen.predcompanion.core.resources.magical_power
import com.aowen.predcompanion.core.resources.mana_regen
import com.aowen.predcompanion.core.resources.max_health
import com.aowen.predcompanion.core.resources.max_mana
import com.aowen.predcompanion.core.resources.movement_speed
import com.aowen.predcompanion.core.resources.omnivamp
import com.aowen.predcompanion.core.resources.physical_armor
import com.aowen.predcompanion.core.resources.physical_pen
import com.aowen.predcompanion.core.resources.physical_power
import com.aowen.predcompanion.core.resources.tenacity
import com.aowen.predcompanion.core.resources.unknown
import com.aowen.predcompanion.core.model.data.ItemStat
import org.junit.Assert.assertEquals
import org.junit.Test

class ItemStatDrawablesTest {

    @Test
    fun `every item stat maps to its icon`() {
        val expected = mapOf(
            ItemStat.ABILITY_HASTE to Res.drawable.ability_haste,
            ItemStat.MAX_HEALTH to Res.drawable.max_health,
            ItemStat.MAX_MANA to Res.drawable.max_mana,
            ItemStat.HEALTH_REGEN to Res.drawable.health_regen,
            ItemStat.MANA_REGEN to Res.drawable.mana_regen,
            ItemStat.PHYSICAL_POWER to Res.drawable.physical_power,
            ItemStat.MAGICAL_POWER to Res.drawable.magical_power,
            ItemStat.ATTACK_SPEED to Res.drawable.attack_speed,
            ItemStat.PHYSICAL_ARMOR to Res.drawable.physical_armor,
            ItemStat.MAGICAL_ARMOR to Res.drawable.magical_armor,
            ItemStat.PHYSICAL_PENETRATION to Res.drawable.physical_pen,
            ItemStat.PERCENT_PHYSICAL_PENETRATION to Res.drawable.physical_pen,
            ItemStat.MAGICAL_PENETRATION to Res.drawable.magical_pen,
            ItemStat.PERCENT_MAGICAL_PENETRATION to Res.drawable.magical_pen,
            ItemStat.CRITICAL_CHANCE to Res.drawable.critical_chance,
            ItemStat.GOLD_PER_SECOND to Res.drawable.gold_per_second,
            ItemStat.TENACITY to Res.drawable.tenacity,
            ItemStat.MOVEMENT_SPEED to Res.drawable.movement_speed,
            ItemStat.LIFESTEAL to Res.drawable.lifesteal,
            ItemStat.MAGICAL_LIFESTEAL to Res.drawable.magical_lifesteal,
            ItemStat.OMNIVAMP to Res.drawable.omnivamp,
            ItemStat.HEAL_SHIELD_INCREASE to Res.drawable.heal_shield_increase,
            ItemStat.UNKNOWN to Res.drawable.unknown,
        )

        assertEquals(expected, ItemStat.entries.associateWith { it.iconRes })
    }
}
