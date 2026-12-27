package com.aowen.predcompanion.feature.collections.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val collectionsNavKeys = navKeySerializers {
    subclass(CollectionsNavKey.serializer())
    subclass(EternalDetailsNavKey.serializer())
    subclass(HeroDetailsNavKey.serializer())
    subclass(ItemDetailsNavKey.serializer())
}
