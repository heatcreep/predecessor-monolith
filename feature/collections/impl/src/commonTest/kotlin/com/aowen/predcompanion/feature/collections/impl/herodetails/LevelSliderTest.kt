package com.aowen.predcompanion.feature.collections.impl.herodetails

import kotlin.test.Test
import kotlin.test.assertEquals

class LevelSliderTest {

    /** Where a Material slider can rest: both ends plus the evenly spaced steps between them. */
    private val stops = (0..LEVEL_SLIDER_STEPS + 1).map {
        MAX_LEVEL_INDEX * (it.toFloat() / (LEVEL_SLIDER_STEPS + 1))
    }

    @Test
    fun `each stop on the slider is the next level`() {
        assertEquals((0..17).toList(), stops.map(::levelIndexAt))
    }
}
