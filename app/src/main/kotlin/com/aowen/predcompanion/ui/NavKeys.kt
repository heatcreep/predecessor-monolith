package com.aowen.predcompanion.ui

import com.aowen.predcompanion.feature.auth.api.navigation.authNavKeys
import com.aowen.predcompanion.feature.builds.api.navigation.buildsNavKeys
import com.aowen.predcompanion.feature.collections.api.navigation.collectionsNavKeys
import com.aowen.predcompanion.feature.home.api.navigation.homeNavKeys
import com.aowen.predcompanion.feature.profile.api.navigation.profileNavKeys
import com.aowen.predcompanion.feature.search.api.navigation.searchNavKeys
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.plus

/** Every screen key in the app. Each feature's api module lists its own. */
val predCompanionNavKeys: SerializersModule =
    authNavKeys + buildsNavKeys + collectionsNavKeys + homeNavKeys + profileNavKeys + searchNavKeys
