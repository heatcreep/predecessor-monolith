package com.aowen.predcompanion.core.model.data

import java.util.Locale
import kotlin.test.Test
import kotlin.test.assertEquals

class OneDecimalParityTest {

    @Test
    fun `matches the Java formatting it replaced`() {
        for (matches in 1..200) {
            for (total in 0..2000) {
                val average = total.toFloat() / matches.toFloat()
                assertEquals(String.format(Locale.US, "%.1f", average), average.toOneDecimalString())
            }
        }
    }
}
