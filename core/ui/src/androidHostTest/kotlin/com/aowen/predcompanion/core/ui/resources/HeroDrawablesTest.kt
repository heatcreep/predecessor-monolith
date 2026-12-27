package com.aowen.predcompanion.core.ui.resources

import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.carry
import com.aowen.predcompanion.core.resources.jungle
import com.aowen.predcompanion.core.resources.midlane
import com.aowen.predcompanion.core.resources.offlane
import com.aowen.predcompanion.core.resources.simple_assassin
import com.aowen.predcompanion.core.resources.simple_carry
import com.aowen.predcompanion.core.resources.simple_fighter
import com.aowen.predcompanion.core.resources.simple_jungle
import com.aowen.predcompanion.core.resources.simple_mid
import com.aowen.predcompanion.core.resources.simple_offlane
import com.aowen.predcompanion.core.resources.simple_support
import com.aowen.predcompanion.core.resources.simple_tank
import com.aowen.predcompanion.core.resources.support
import com.aowen.predcompanion.core.resources.unknown
import com.aowen.predcompanion.core.model.data.HeroClass
import com.aowen.predcompanion.core.model.data.HeroRole
import org.junit.Assert.assertEquals
import org.junit.Test

class HeroDrawablesTest {

    @Test
    fun `every hero role maps to its drawables`() {
        val expected = mapOf(
            HeroRole.Offlane to (Res.drawable.offlane to Res.drawable.simple_offlane),
            HeroRole.Jungle to (Res.drawable.jungle to Res.drawable.simple_jungle),
            HeroRole.Midlane to (Res.drawable.midlane to Res.drawable.simple_mid),
            HeroRole.Carry to (Res.drawable.carry to Res.drawable.simple_carry),
            HeroRole.Support to (Res.drawable.support to Res.drawable.simple_support),
            HeroRole.Unknown to (Res.drawable.unknown to Res.drawable.unknown),
        )

        assertEquals(expected, HeroRole.entries.associateWith { it.drawableId to it.simpleDrawableId })
    }

    @Test
    fun `every hero class maps to its icon`() {
        val expected = mapOf(
            HeroClass.MAGE to Res.drawable.simple_mid,
            HeroClass.SUPPORT to Res.drawable.simple_support,
            HeroClass.SHARPSHOOTER to Res.drawable.simple_carry,
            HeroClass.TANK to Res.drawable.simple_tank,
            HeroClass.FIGHTER to Res.drawable.simple_fighter,
            HeroClass.ASSASSIN to Res.drawable.simple_assassin,
            HeroClass.UNKNOWN to Res.drawable.unknown,
        )

        assertEquals(expected, HeroClass.entries.associateWith { it.iconRes })
    }
}
