package com.aowen.predcompanion.core.model.data

data class HeroStatistics(
    val heroId: String = "",
    val heroImageSrc: String? = null,
    val name: String = "",
    val heroName: String = "",
    val winRate: Float = 0f,
    val pickRate: Float = 0f,
    val banRate: Float = 0f,
    val change: RateChange? = null,
    val patch: String? = null,
    val previousPatch: String? = null,
)

/** How far each rate moved since the previous patch, as a fraction of one. */
data class RateChange(
    val winRate: Float,
    val pickRate: Float,
    val banRate: Float,
)
