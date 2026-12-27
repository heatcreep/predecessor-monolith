package com.aowen.predcompanion.core.data.model

import kotlin.test.Test
import kotlin.test.assertEquals

class DecimalFormattingTest {

    @Test
    fun `exact halves round to even`() {
        assertEquals("0.12", 0.125f.toDecimal("#.##"))
        assertEquals("0.38", 0.375f.toDecimal("#.##"))
    }

    @Test
    fun `keeps a leading zero and drops trailing zeros`() {
        assertEquals("0.5", 0.5f.toDecimal("#.##"))
        assertEquals("2", 2.0f.toDecimal("#.##"))
    }

    @Test
    fun `large values are not grouped`() {
        assertEquals("1234.5", 1234.5f.toDecimal())
    }
}
