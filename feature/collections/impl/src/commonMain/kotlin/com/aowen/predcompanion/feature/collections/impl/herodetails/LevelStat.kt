package com.aowen.predcompanion.feature.collections.impl.herodetails

/** The text for a per-level stat at [levelIndex], or null if the hero does not have it. */
internal fun statAtLevel(values: List<Double>, levelIndex: Int): String? =
    values.getOrNull(levelIndex)?.toString()
