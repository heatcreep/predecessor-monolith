package com.aowen.predcompanion.feature.home.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val homeNavKeys = navKeySerializers {
    subclass(HomeNavKey.serializer())
    subclass(HeroWinPickRateNavKey.serializer())
    subclass(MatchDetailsNavKey.serializer())
    subclass(PlayerDetailsNavKey.serializer())
}
