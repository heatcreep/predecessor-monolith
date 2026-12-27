package com.aowen.predcompanion.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "hero_details")
data class HeroDetailsEntity(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val displayName: String = "",
    val imageUrl: String? = null,
    val posterImageId: String? = null,
    val stats: List<Int> = emptyList(),
    val classes: List<String> = emptyList(),
    val roles: List<String> = emptyList(),
    val abilities: List<AbilityDetailsEntity> = emptyList(),
    val baseStats: HeroBaseStatsEntity = HeroBaseStatsEntity(),
)

@Serializable
data class AbilityDetailsEntity(
    val displayName: String,
    val image: String,
    val gameDescription: String,
    val menuDescription: String? = null,
    val cooldown: List<Float?>,
    val cost: List<Float>,
)

@Serializable
data class HeroBaseStatsEntity(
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
