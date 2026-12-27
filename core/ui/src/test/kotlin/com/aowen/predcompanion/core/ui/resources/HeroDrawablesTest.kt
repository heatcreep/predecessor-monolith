package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.model.data.HeroClass
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.resources.R
import org.junit.Assert.assertEquals
import org.junit.Test

class HeroDrawablesTest {

    @Test
    fun `every hero role maps to its drawables`() {
        val expected = mapOf(
            HeroRole.Offlane to (R.drawable.offlane to R.drawable.simple_offlane),
            HeroRole.Jungle to (R.drawable.jungle to R.drawable.simple_jungle),
            HeroRole.Midlane to (R.drawable.midlane to R.drawable.simple_mid),
            HeroRole.Carry to (R.drawable.carry to R.drawable.simple_carry),
            HeroRole.Support to (R.drawable.support to R.drawable.simple_support),
            HeroRole.Unknown to (R.drawable.unknown to R.drawable.unknown),
        )

        assertEquals(expected, HeroRole.entries.associateWith { it.drawableId to it.simpleDrawableId })
    }

    @Test
    fun `every hero class maps to its icon`() {
        val expected = mapOf(
            HeroClass.MAGE to R.drawable.simple_mid,
            HeroClass.SUPPORT to R.drawable.simple_support,
            HeroClass.SHARPSHOOTER to R.drawable.simple_carry,
            HeroClass.TANK to R.drawable.simple_tank,
            HeroClass.FIGHTER to R.drawable.simple_fighter,
            HeroClass.ASSASSIN to R.drawable.simple_assassin,
            HeroClass.UNKNOWN to R.drawable.unknown,
        )

        assertEquals(expected, HeroClass.entries.associateWith { it.iconRes })
    }
}
