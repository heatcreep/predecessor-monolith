package com.aowen.predcompanion.feature.auth.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val authNavKeys = navKeySerializers {
    subclass(AuthNavKey.serializer())
}
