package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.model.data.ItemStat
import com.aowen.predcompanion.core.network.apollo.type.ItemDescriptionStat
import kotlin.test.Test
import kotlin.test.assertEquals

class ItemStatMappingTest {

    @Test
    fun `network stats map to item stats`() {
        assertEquals(ItemStat.MAX_HEALTH, ItemDescriptionStat.HEALTH.toItemStat())
        assertEquals(ItemStat.HEALTH_REGEN, ItemDescriptionStat.BASE_HEALTH_REGENERATION.toItemStat())
        assertEquals(ItemStat.HEAL_SHIELD_INCREASE, ItemDescriptionStat.HEAL_AND_SHIELD_POWER.toItemStat())
        assertEquals(ItemStat.PERCENT_MAGICAL_PENETRATION, ItemDescriptionStat.PERC_MAGICAL_PENETRATION.toItemStat())
        assertEquals(ItemStat.UNKNOWN, ItemDescriptionStat.DEFAULT.toItemStat())
        assertEquals(ItemStat.UNKNOWN, ItemDescriptionStat.UNKNOWN__.toItemStat())
    }

    @Test
    fun `labels match what the app already shows`() {
        assertEquals("Max Mana", ItemStat.MAX_MANA.label)
        assertEquals("% Physical Penetration", ItemStat.PERCENT_PHYSICAL_PENETRATION.label)
        assertEquals("Heal and Shield Increase", ItemStat.HEAL_SHIELD_INCREASE.label)
    }
}
