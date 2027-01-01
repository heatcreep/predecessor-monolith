package com.aowen.predcompanion.feature.collections.impl.herodetails

import com.aowen.predcompanion.core.model.data.toOneDecimalString

/**
 * The text for a per-level stat at [levelIndex], or null if the hero does not have it.
 * [values] is the base value followed by what each later level adds.
 */
internal fun statAtLevel(values: List<Double>, levelIndex: Int): String? =
    if (levelIndex in values.indices) {
        values.take(levelIndex + 1).sum().toOneDecimalString()
    } else {
        null
    }
