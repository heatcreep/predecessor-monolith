package com.aowen.predcompanion.core.data.repository.builds

import com.aowen.predcompanion.core.network.apollo.type.AbilityKey
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SkillOrderTest {

    @Test
    fun `abilities map to the rows of the skill grid`() {
        val order = listOf(AbilityKey.PRIMARY, AbilityKey.SECONDARY, AbilityKey.ULTIMATE, AbilityKey.ALTERNATE)

        assertEquals(listOf(1, 2, 3, 4), skillOrderOf(listOf(order)))
    }

    @Test
    fun `an ability without a row keeps its level so later levels do not shift`() {
        assertEquals(listOf(0, 1), skillOrderOf(listOf(listOf(AbilityKey.BASIC, AbilityKey.PRIMARY))))
    }

    @Test
    fun `the first module that has an order wins`() {
        val orders = listOf(null, emptyList(), listOf(AbilityKey.ULTIMATE), listOf(AbilityKey.PRIMARY))

        assertEquals(listOf(3), skillOrderOf(orders))
    }

    @Test
    fun `there is no skill order when no module has one`() {
        assertNull(skillOrderOf(listOf(null, emptyList())))
    }
}
