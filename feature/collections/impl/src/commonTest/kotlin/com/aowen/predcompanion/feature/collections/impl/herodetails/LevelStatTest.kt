package com.aowen.predcompanion.feature.collections.impl.herodetails

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LevelStatTest {

    @Test
    fun `shows the value for the level`() {
        assertEquals("29.4", statAtLevel(listOf(460.0, 29.4), 1))
    }

    @Test
    fun `a stat the hero does not have has no value`() {
        assertNull(statAtLevel(emptyList(), 0))
    }
}
