package com.aowen.predcompanion.core.ui.resources

import org.jetbrains.compose.resources.DrawableResource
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

val ItemStat.iconRes: DrawableResource
    get() = when (this) {
        ItemStat.ABILITY_HASTE -> Res.drawable.ability_haste
        ItemStat.MAX_HEALTH -> Res.drawable.max_health
        ItemStat.MAX_MANA -> Res.drawable.max_mana
        ItemStat.HEALTH_REGEN -> Res.drawable.health_regen
        ItemStat.MANA_REGEN -> Res.drawable.mana_regen
        ItemStat.PHYSICAL_POWER -> Res.drawable.physical_power
        ItemStat.MAGICAL_POWER -> Res.drawable.magical_power
        ItemStat.ATTACK_SPEED -> Res.drawable.attack_speed
        ItemStat.PHYSICAL_ARMOR -> Res.drawable.physical_armor
        ItemStat.MAGICAL_ARMOR -> Res.drawable.magical_armor
        ItemStat.PHYSICAL_PENETRATION -> Res.drawable.physical_pen
        ItemStat.MAGICAL_PENETRATION -> Res.drawable.magical_pen
        ItemStat.CRITICAL_CHANCE -> Res.drawable.critical_chance
        ItemStat.GOLD_PER_SECOND -> Res.drawable.gold_per_second
        ItemStat.TENACITY -> Res.drawable.tenacity
        ItemStat.MOVEMENT_SPEED -> Res.drawable.movement_speed
        ItemStat.LIFESTEAL -> Res.drawable.lifesteal
        ItemStat.UNKNOWN -> Res.drawable.unknown
        ItemStat.PERCENT_PHYSICAL_PENETRATION -> Res.drawable.physical_pen
        ItemStat.PERCENT_MAGICAL_PENETRATION -> Res.drawable.magical_pen
        ItemStat.MAGICAL_LIFESTEAL -> Res.drawable.magical_lifesteal
        ItemStat.OMNIVAMP -> Res.drawable.omnivamp
        ItemStat.HEAL_SHIELD_INCREASE -> Res.drawable.heal_shield_increase
    }
