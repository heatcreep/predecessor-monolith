package com.aowen.predcompanion.core.ui.model.helpers

import kotlin.test.Test
import kotlin.test.assertEquals

class StringFormattersTest {

    @Test
    fun `toPercentageString with default decimals`() {
        assertEquals("55%", 0.55f.toPercentageString())
    }

    @Test
    fun `toPercentageString with one decimal`() {
        assertEquals("55.5%", 0.555f.toPercentageString(1))
    }

    @Test
    fun `toPercentageString with two decimals`() {
        assertEquals("55.56%", 0.5556f.toPercentageString(2))
    }

    @Test
    fun `toPercentageString zero`() {
        assertEquals("0%", 0.0f.toPercentageString())
    }

    @Test
    fun `toPercentageString full 100 percent`() {
        assertEquals("100%", 1.0f.toPercentageString())
    }

    @Test
    fun `toDecimalString rounds and keeps trailing zeros`() {
        assertEquals("1.9", 1.94.toDecimalString(1))
        assertEquals("2.0", 1.96.toDecimalString(1))
        assertEquals("0.0", 0.0.toDecimalString(1))
        assertEquals("-0.5", (-0.5).toDecimalString(1))
    }

    @Test
    fun `toSignedString always shows the sign`() {
        assertEquals("+26", 26L.toSignedString())
        assertEquals("-5", (-5L).toSignedString())
        assertEquals("+0", 0L.toSignedString())
    }
}
