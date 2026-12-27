package com.aowen.predcompanion.core.ui.resources

import org.jetbrains.compose.resources.DrawableResource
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

val HeroRole.drawableId: DrawableResource
    get() = when (this) {
        HeroRole.Offlane -> Res.drawable.offlane
        HeroRole.Jungle -> Res.drawable.jungle
        HeroRole.Midlane -> Res.drawable.midlane
        HeroRole.Carry -> Res.drawable.carry
        HeroRole.Support -> Res.drawable.support
        HeroRole.Unknown -> Res.drawable.unknown
    }

val HeroRole.simpleDrawableId: DrawableResource
    get() = when (this) {
        HeroRole.Offlane -> Res.drawable.simple_offlane
        HeroRole.Jungle -> Res.drawable.simple_jungle
        HeroRole.Midlane -> Res.drawable.simple_mid
        HeroRole.Carry -> Res.drawable.simple_carry
        HeroRole.Support -> Res.drawable.simple_support
        HeroRole.Unknown -> Res.drawable.unknown
    }

val HeroClass.iconRes: DrawableResource
    get() = when (this) {
        HeroClass.MAGE -> Res.drawable.simple_mid
        HeroClass.SUPPORT -> Res.drawable.simple_support
        HeroClass.SHARPSHOOTER -> Res.drawable.simple_carry
        HeroClass.TANK -> Res.drawable.simple_tank
        HeroClass.FIGHTER -> Res.drawable.simple_fighter
        HeroClass.ASSASSIN -> Res.drawable.simple_assassin
        HeroClass.UNKNOWN -> Res.drawable.unknown
    }
