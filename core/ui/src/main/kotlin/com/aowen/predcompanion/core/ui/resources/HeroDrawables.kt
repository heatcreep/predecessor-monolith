package com.aowen.predcompanion.core.ui.resources

import androidx.annotation.DrawableRes
import com.aowen.predcompanion.core.model.data.HeroClass
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.resources.R

@get:DrawableRes
val HeroRole.drawableId: Int
    get() = when (this) {
        HeroRole.Offlane -> R.drawable.offlane
        HeroRole.Jungle -> R.drawable.jungle
        HeroRole.Midlane -> R.drawable.midlane
        HeroRole.Carry -> R.drawable.carry
        HeroRole.Support -> R.drawable.support
        HeroRole.Unknown -> R.drawable.unknown
    }

@get:DrawableRes
val HeroRole.simpleDrawableId: Int
    get() = when (this) {
        HeroRole.Offlane -> R.drawable.simple_offlane
        HeroRole.Jungle -> R.drawable.simple_jungle
        HeroRole.Midlane -> R.drawable.simple_mid
        HeroRole.Carry -> R.drawable.simple_carry
        HeroRole.Support -> R.drawable.simple_support
        HeroRole.Unknown -> R.drawable.unknown
    }

@get:DrawableRes
val HeroClass.iconRes: Int
    get() = when (this) {
        HeroClass.MAGE -> R.drawable.simple_mid
        HeroClass.SUPPORT -> R.drawable.simple_support
        HeroClass.SHARPSHOOTER -> R.drawable.simple_carry
        HeroClass.TANK -> R.drawable.simple_tank
        HeroClass.FIGHTER -> R.drawable.simple_fighter
        HeroClass.ASSASSIN -> R.drawable.simple_assassin
        HeroClass.UNKNOWN -> R.drawable.unknown
    }
