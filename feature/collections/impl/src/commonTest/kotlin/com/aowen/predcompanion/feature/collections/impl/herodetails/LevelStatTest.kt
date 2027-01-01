package com.aowen.predcompanion.feature.collections.impl.herodetails

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LevelStatTest {

    @Test
    fun `adds each level's gain to the base value`() {
        val maxHealth = listOf(640.0, 86.1, 90.7125)

        assertEquals("640.0", statAtLevel(maxHealth, 0))
        assertEquals("726.1", statAtLevel(maxHealth, 1))
        assertEquals("816.8", statAtLevel(maxHealth, 2))
    }

    @Test
    fun `has no value for a level the data does not reach`() {
        assertNull(statAtLevel(listOf(640.0), 1))
    }

    @Test
    fun `a stat the hero does not have has no value`() {
        assertNull(statAtLevel(emptyList(), 0))
    }

    @Test
    fun `rounds to one decimal place`() {
        assertEquals("36.4", statAtLevel(listOf(36.39999999999998), 0))
        assertEquals("0.1", statAtLevel(listOf(0.14000000000000012), 0))
        assertEquals("3.5", statAtLevel(listOf(3.5), 0))
    }
}
