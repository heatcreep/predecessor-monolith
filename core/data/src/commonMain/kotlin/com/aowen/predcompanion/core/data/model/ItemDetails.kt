package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.data.helpers.ImageHelpers
import com.aowen.predcompanion.core.model.data.HeroClass
import com.aowen.predcompanion.core.model.data.ItemDetails
import com.aowen.predcompanion.core.model.data.ItemDetails.StatDetails
import com.aowen.predcompanion.core.model.data.ItemStat
import com.aowen.predcompanion.core.model.data.Rarity
import com.aowen.predcompanion.core.model.data.SlotType
import com.aowen.predcompanion.core.network.apollo.fragment.ItemFragment
import com.aowen.predcompanion.core.network.apollo.type.ItemDescriptionStat
import com.aowen.predcompanion.core.network.apollo.type.ItemRarity
import com.aowen.predcompanion.core.network.apollo.type.HeroClass as ApolloHeroClass
import com.aowen.predcompanion.core.network.apollo.type.SlotType as ApolloSlotType

fun ItemFragment.asItemDetails(): ItemDetails {
    val itemData = this.data ?: return ItemDetails()
    val rarity = when (itemData.rarity) {
        ItemRarity.UNCOMMON -> Rarity.UNCOMMON
        ItemRarity.RARE -> Rarity.RARE
        ItemRarity.EPIC -> Rarity.EPIC
        ItemRarity.LEGENDARY -> Rarity.LEGENDARY
        else -> Rarity.COMMON
    }

    val heroClass = when (itemData.`class`) {
        ApolloHeroClass.FIGHTER -> HeroClass.FIGHTER
        ApolloHeroClass.TANK -> HeroClass.TANK
        ApolloHeroClass.ASSASSIN -> HeroClass.ASSASSIN
        ApolloHeroClass.MAGE -> HeroClass.MAGE
        ApolloHeroClass.SUPPORT -> HeroClass.SUPPORT
        ApolloHeroClass.SHARPSHOOTER -> HeroClass.SHARPSHOOTER
        else -> HeroClass.UNKNOWN
    }

    val slotType = when (itemData.slotType) {
        ApolloSlotType.TRINKET -> SlotType.TRINKET
        ApolloSlotType.CREST -> SlotType.CREST
        ApolloSlotType.ACTIVE -> SlotType.ACTIVE
        else -> SlotType.PASSIVE
    }
    return ItemDetails(
        id = this.id,
        gameId = itemData.gameId.toString(),
        name = itemData.name,
        displayName = itemData.displayName,
        imageSrc = ImageHelpers.buildAssetsUrl(itemData.icon),
        price = itemData.price,
        totalPrice = itemData.totalPrice,
        slotType = slotType,
        rarity = rarity,
        aggressionType = null,
        heroClass = heroClass,
        stats = itemData.stats.map { it.createStatDetails() },
        effects = itemData.effects.map {
            ItemDetails.EffectDetails(
                name = it.name,
                active = it.active,
                condition = it.condition,
                cooldown = it.cooldown,
                menuDescription = it.text,
            )

        }
    )
}

private fun Double.toStatValue(): String {
    val isWholeNumber = this == this.toLong().toDouble()
    return if (isWholeNumber) {
        this.toInt().toString()
    } else {
        this.toFloat().toPercentageString()
    }
}

fun Float.toPercentageString(): String {
    return "${(this * 100).toInt()}%"
}

private fun ItemFragment.Stat.createStatDetails(): StatDetails {
    val itemStat = stat.toItemStat()
    return StatDetails(stat = itemStat, name = itemStat.label, value = value.toStatValue())
}

internal fun ItemDescriptionStat.toItemStat(): ItemStat = when (this) {
    ItemDescriptionStat.ABILITY_HASTE -> ItemStat.ABILITY_HASTE
    ItemDescriptionStat.HEALTH -> ItemStat.MAX_HEALTH
    ItemDescriptionStat.MANA -> ItemStat.MAX_MANA
    ItemDescriptionStat.BASE_HEALTH_REGENERATION -> ItemStat.HEALTH_REGEN
    ItemDescriptionStat.BASE_MANA_REGENERATION -> ItemStat.MANA_REGEN
    ItemDescriptionStat.PHYSICAL_POWER -> ItemStat.PHYSICAL_POWER
    ItemDescriptionStat.MAGICAL_POWER -> ItemStat.MAGICAL_POWER
    ItemDescriptionStat.ATTACK_SPEED -> ItemStat.ATTACK_SPEED
    ItemDescriptionStat.PHYSICAL_ARMOR -> ItemStat.PHYSICAL_ARMOR
    ItemDescriptionStat.MAGICAL_ARMOR -> ItemStat.MAGICAL_ARMOR
    ItemDescriptionStat.PHYSICAL_PENETRATION -> ItemStat.PHYSICAL_PENETRATION
    ItemDescriptionStat.MAGICAL_PENETRATION -> ItemStat.MAGICAL_PENETRATION
    ItemDescriptionStat.CRITICAL_CHANCE -> ItemStat.CRITICAL_CHANCE
    ItemDescriptionStat.GOLD_PER_SECOND -> ItemStat.GOLD_PER_SECOND
    ItemDescriptionStat.TENACITY -> ItemStat.TENACITY
    ItemDescriptionStat.MOVEMENT_SPEED -> ItemStat.MOVEMENT_SPEED
    ItemDescriptionStat.LIFESTEAL -> ItemStat.LIFESTEAL
    ItemDescriptionStat.DEFAULT -> ItemStat.UNKNOWN
    ItemDescriptionStat.PERC_PHYSICAL_PENETRATION -> ItemStat.PERCENT_PHYSICAL_PENETRATION
    ItemDescriptionStat.PERC_MAGICAL_PENETRATION -> ItemStat.PERCENT_MAGICAL_PENETRATION
    ItemDescriptionStat.MAGICAL_LIFESTEAL -> ItemStat.MAGICAL_LIFESTEAL
    ItemDescriptionStat.OMNIVAMP -> ItemStat.OMNIVAMP
    ItemDescriptionStat.HEAL_AND_SHIELD_POWER -> ItemStat.HEAL_SHIELD_INCREASE
    ItemDescriptionStat.UNKNOWN__ -> ItemStat.UNKNOWN
}
