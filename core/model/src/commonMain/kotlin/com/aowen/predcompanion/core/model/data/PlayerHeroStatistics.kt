package com.aowen.predcompanion.core.model.data

import kotlin.math.roundToLong

data class PlayerHeroStatistics(
    val heroId: String,
    val heroName: String,
    val matchCount: Int,
    val matchesWon: Int,
    val totalKills: Int,
    val totalDeaths: Int,
    val totalAssists: Int
) {
    val winRate: Float = matchesWon.toFloat() / matchCount.toFloat()

    val averageKills: Float = totalKills.toFloat() / matchCount.toFloat()
    val averageKillsAsString: String = averageKills.toOneDecimalString()

    val averageDeaths: Float = totalDeaths.toFloat() / matchCount.toFloat()
    val averageDeathsAsString: String = averageDeaths.toOneDecimalString()

    val averageAssists: Float = totalAssists.toFloat() / matchCount.toFloat()
    val averageAssistsAsString: String = averageAssists.toOneDecimalString()
}

// String.format is JVM-only
internal fun Float.toOneDecimalString(): String {
    if (!isFinite()) return toString()
    val tenths = (this * 10.0).roundToLong()
    return "${tenths / 10}.${tenths % 10}"
}
