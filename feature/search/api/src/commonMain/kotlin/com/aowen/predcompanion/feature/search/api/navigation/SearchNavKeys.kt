package com.aowen.predcompanion.feature.search.api.navigation

import com.aowen.predcompanion.core.navigation.navKeySerializers
import kotlinx.serialization.modules.subclass

val searchNavKeys = navKeySerializers {
    subclass(SearchNavKey.serializer())
}
