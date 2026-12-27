package com.aowen.predcompanion.feature.profile.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val profileNavKeys = navKeySerializers {
    subclass(ProfileNavKey.serializer())
}
