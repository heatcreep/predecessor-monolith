package com.aowen.predcompanion.feature.collections.impl.herodetails

import kotlin.math.roundToInt

/** Heroes have 18 levels, indexed from 0. */
internal const val MAX_LEVEL_INDEX = 17

/** The stops between the two ends of the slider, so that each stop is one level. */
internal const val LEVEL_SLIDER_STEPS = MAX_LEVEL_INDEX - 1

/** Rounds, because a stop can land a hair below its whole number. */
internal fun levelIndexAt(sliderValue: Float): Int = sliderValue.roundToInt()
