package com.aowen.predcompanion.core.model.data

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class HeroBuildTest {

    @Test
    fun `item modules get distinct UUID formatted ids`() {
        val first = assertIdFormat(HeroBuild.ItemModule().id)
        val second = assertIdFormat(HeroBuild.ItemModule().id)

        assertNotEquals(first, second)
    }

    private fun assertIdFormat(id: String?): String {
        assertEquals(listOf(8, 4, 4, 4, 12), id.orEmpty().split("-").map { it.length })
        return id.orEmpty()
    }
}
