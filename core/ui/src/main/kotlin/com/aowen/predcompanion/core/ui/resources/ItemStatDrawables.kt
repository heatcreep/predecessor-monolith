package com.aowen.predcompanion.core.ui.resources

import androidx.annotation.DrawableRes
import com.aowen.predcompanion.core.model.data.ItemStat
import com.aowen.predcompanion.core.resources.R

@get:DrawableRes
val ItemStat.iconRes: Int
    get() = when (this) {
        ItemStat.ABILITY_HASTE -> R.drawable.ability_haste
        ItemStat.MAX_HEALTH -> R.drawable.max_health
        ItemStat.MAX_MANA -> R.drawable.max_mana
        ItemStat.HEALTH_REGEN -> R.drawable.health_regen
        ItemStat.MANA_REGEN -> R.drawable.mana_regen
        ItemStat.PHYSICAL_POWER -> R.drawable.physical_power
        ItemStat.MAGICAL_POWER -> R.drawable.magical_power
        ItemStat.ATTACK_SPEED -> R.drawable.attack_speed
        ItemStat.PHYSICAL_ARMOR -> R.drawable.physical_armor
        ItemStat.MAGICAL_ARMOR -> R.drawable.magical_armor
        ItemStat.PHYSICAL_PENETRATION -> R.drawable.physical_pen
        ItemStat.MAGICAL_PENETRATION -> R.drawable.magical_pen
        ItemStat.CRITICAL_CHANCE -> R.drawable.critical_chance
        ItemStat.GOLD_PER_SECOND -> R.drawable.gold_per_second
        ItemStat.TENACITY -> R.drawable.tenacity
        ItemStat.MOVEMENT_SPEED -> R.drawable.movement_speed
        ItemStat.LIFESTEAL -> R.drawable.lifesteal
        ItemStat.UNKNOWN -> R.drawable.unknown
        ItemStat.PERCENT_PHYSICAL_PENETRATION -> R.drawable.physical_pen
        ItemStat.PERCENT_MAGICAL_PENETRATION -> R.drawable.magical_pen
        ItemStat.MAGICAL_LIFESTEAL -> R.drawable.magical_lifesteal
        ItemStat.OMNIVAMP -> R.drawable.omnivamp
        ItemStat.HEAL_SHIELD_INCREASE -> R.drawable.heal_shield_increase
    }
