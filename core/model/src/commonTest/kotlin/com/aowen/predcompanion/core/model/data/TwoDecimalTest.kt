package com.aowen.predcompanion.core.model.data

import kotlin.test.Test
import kotlin.test.assertEquals

class TwoDecimalTest {

    @Test
    fun `keeps two decimal places including trailing zeros`() {
        assertEquals("51.95", 51.952.toTwoDecimalString())
        assertEquals("6.30", 6.3.toTwoDecimalString())
        assertEquals("0.05", 0.046.toTwoDecimalString())
        assertEquals("0.00", 0.0.toTwoDecimalString())
    }
}
