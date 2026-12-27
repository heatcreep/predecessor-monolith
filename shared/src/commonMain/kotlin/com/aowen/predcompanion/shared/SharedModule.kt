package com.aowen.predcompanion.shared

import com.aowen.predcompanion.feature.profile.api.navigation.profileNavKeys
import com.aowen.predcompanion.feature.profile.impl.di.profileModule
import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.feature.builds.api.navigation.buildsNavKeys
import com.aowen.predcompanion.feature.builds.impl.di.buildsModule
import com.aowen.predcompanion.feature.collections.api.navigation.collectionsNavKeys
import com.aowen.predcompanion.feature.collections.impl.di.collectionsModule
import com.aowen.predcompanion.feature.home.api.navigation.homeNavKeys
import com.aowen.predcompanion.feature.home.impl.di.homeModule
import com.aowen.predcompanion.feature.search.api.navigation.searchNavKeys
import com.aowen.predcompanion.feature.search.impl.di.searchModule
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.plus
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/** Everything the shared screens need. Grows as features are converted. */
val sharedModule = module {
    includes(homeModule, collectionsModule, buildsModule, searchModule, profileModule)

    viewModelOf(::AppDataViewModel)
    viewModelOf(::SignInViewModel)
}

/** Every screen key in the app. Each feature's api module lists its own. */
internal val sharedNavKeys: SerializersModule =
    homeNavKeys + collectionsNavKeys + searchNavKeys + buildsNavKeys + profileNavKeys
