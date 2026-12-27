package com.aowen.predcompanion.feature.builds.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val buildsNavKeys = navKeySerializers {
    subclass(BuildsListNavKey.serializer())
    subclass(BuildDetailsNavKey.serializer())
}
