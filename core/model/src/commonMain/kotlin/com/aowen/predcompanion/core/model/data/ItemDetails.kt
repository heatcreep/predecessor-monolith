package com.aowen.predcompanion.core.model.data

data class ItemDetails(
    val id: String = "",
    val gameId: String = "",
    val name: String = "",
    val displayName: String = "",
    val imageSrc: String = "",
    val price: Int? = 0,
    val totalPrice: Int = 0,
    val slotType: SlotType = SlotType.PASSIVE,
    val rarity: Rarity = Rarity.COMMON,
    val aggressionType: AggressionType? = null,
    val heroClass: HeroClass = HeroClass.UNKNOWN,
    val requiredLevel: Int? = null,
    val stats: List<StatDetails> = emptyList(),
    val effects: List<EffectDetails?> = emptyList(),
) {
    data class EffectDetails(
        val name: String = "",
        val active: Boolean = false,
        val condition: String? = "",
        val cooldown: String? = "",
        val menuDescription: String? = "",
    )


    data class StatDetails(
        val stat: ItemStat,
        val name: String = "",
        val value: String = "",
    )
}

enum class ItemStat(val label: String) {
    ABILITY_HASTE("Ability Haste"),
    MAX_HEALTH("Max Health"),
    MAX_MANA("Max Mana"),
    HEALTH_REGEN("Health Regen"),
    MANA_REGEN("Mana Regen"),
    PHYSICAL_POWER("Physical Power"),
    MAGICAL_POWER("Magical Power"),
    ATTACK_SPEED("Attack Speed"),
    PHYSICAL_ARMOR("Physical Armor"),
    MAGICAL_ARMOR("Magical Armor"),
    PHYSICAL_PENETRATION("Physical Penetration"),
    MAGICAL_PENETRATION("Magical Penetration"),
    CRITICAL_CHANCE("Critical Chance"),
    GOLD_PER_SECOND("Gold Per Second"),
    TENACITY("Tenacity"),
    MOVEMENT_SPEED("Movement Speed"),
    LIFESTEAL("Lifesteal"),
    UNKNOWN("Unknown"),
    PERCENT_PHYSICAL_PENETRATION("% Physical Penetration"),
    PERCENT_MAGICAL_PENETRATION("% Magical Penetration"),
    MAGICAL_LIFESTEAL("Magical Lifesteal"),
    OMNIVAMP("Omnivamp"),
    HEAL_SHIELD_INCREASE("Heal and Shield Increase"),
}

enum class Rarity(val value: String) {
    COMMON("Tier I"),
    UNCOMMON("Tier I"),
    RARE("Tier II"),
    EPIC("Tier III"),
    LEGENDARY("Tier III"),
}

enum class SlotType(val value: String) {
    TRINKET("Trinket"),
    CREST("Crest"),
    ACTIVE("Active"),
    PASSIVE("Passive")
}

enum class AggressionType(val value: String) {
    ANTI_BURST("Anti Burst"),
    ANTI_CRIT("Anti Crit"),
    ANTI_DISRUPTION("Anti Disruption"),
    ANTI_HEAL("Anti Heal"),
    ANTI_MAGIC("Anti Magic"),
    ANTI_SHIELD("Anti Shield"),
    ANTI_TANK("Anti Tank"),
    AREA_DAMAGE("Area Damage"),
    ATTACK_SPEED("Attack Speed"),
    BURST("Burst"),
    CLEANSE("Cleanse"),
    CRIPPLE("Cripple"),
    CRIT_AMP("Crit Amp"),
    CURSED("Cursed"),
    DAMAGE_AMP("Damage Amp"),
    DEFENSE("Defense"),
    DEFENSIVE_AURA("Defensive Aura"),
    DISRUPTION("Disruption"),
    DUELING("Dueling"),
    ENGAGE("Engage"),
}