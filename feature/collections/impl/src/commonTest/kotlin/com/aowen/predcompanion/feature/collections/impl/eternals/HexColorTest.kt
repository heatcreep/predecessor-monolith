package com.aowen.predcompanion.feature.collections.impl.eternals

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals

class HexColorTest {

    @Test
    fun `reads a category color`() {
        assertEquals(Color(0xFFCE66A0), parseHexColor("#ce66a0"))
    }

    @Test
    fun `a missing or unreadable color is transparent`() {
        assertEquals(Color.Transparent, parseHexColor(""))
        assertEquals(Color.Transparent, parseHexColor("#xyz123"))
    }
}
