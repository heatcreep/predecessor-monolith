package com.aowen.predcompanion.core.model.data


data class AbilityDetails(
    val displayName: String,
    val image: String,
    val gameDescription: String,
    val menuDescription: String? = null,
    val cooldown: List<Float?>,
    val cost: List<Float>,
)

data class HeroDetails(
    val id: String = "",
    val name: String = "",
    val displayName: String = "",
    val imageUrl: String? = null,
    val posterImageId: String? = null,
    val stats: List<Int> = emptyList(),
    val generalStatistic: HeroGeneralStatistic? = null,
    val previousStatistic: HeroGeneralStatistic? = null,
    val classes: List<HeroClass> = emptyList(),
    val roles: List<HeroRole> = emptyList(),
    val abilities: List<AbilityDetails> = emptyList(),
    val baseStats: HeroBaseStats = HeroBaseStats()
) {

    data class HeroGeneralStatistic(
       val matchesPlayed: Int = 0,
        val matchesBanned: Int = 0,
        val winRate: Float = 0f,
    )
    data class HeroBaseStats(
        val maxHealth: List<Double> = emptyList(),
        val healthRegen: List<Double> = emptyList(),
        val maxMana: List<Double> = emptyList(),
        val manaRegen: List<Double> = emptyList(),
        val attackSpeed: List<Double> = emptyList(),
        val physicalArmor: List<Double> = emptyList(),
        val magicalArmor: List<Double> = emptyList(),
        val physicalPower: List<Double> = emptyList(),
        val movementSpeed: Float = 0f,
        val cleave: Float = 0f,
        val attackRange: Float = 0f,
    )
}

data class FavoriteHero(
    val id: Int,
    val gameId: Int,
    val name: String,
    val displayName: String,
    val stats: List<Int>,
    val classes: List<HeroClass>,
    val roles: List<HeroRole>,
    val visible: Boolean,
    val enabled: Boolean,
    val createdAt: String,
    val updatedAt: String,
)