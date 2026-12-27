package com.aowen.predcompanion.core.ui.utils

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals

class HighlightColorTest {

    @Test
    fun `highlighted words are white on a dark background`() {
        assertEquals(Color.White, highlightColor(background = Color(0xFF1C1C1C)))
    }

    @Test
    fun `highlighted words are black on a light background`() {
        assertEquals(Color.Black, highlightColor(background = Color(0xFFEEEEEE)))
    }
}
