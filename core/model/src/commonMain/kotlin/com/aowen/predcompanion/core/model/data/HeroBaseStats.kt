package com.aowen.predcompanion.core.model.data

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
