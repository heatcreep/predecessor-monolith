package com.aowen.predcompanion.shared

import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.core.navigation.navKeySerializers
import com.aowen.predcompanion.feature.builds.api.navigation.buildsNavKeys
import com.aowen.predcompanion.feature.builds.impl.di.buildsModule
import com.aowen.predcompanion.feature.collections.api.navigation.collectionsNavKeys
import com.aowen.predcompanion.feature.collections.impl.di.collectionsModule
import com.aowen.predcompanion.feature.home.api.navigation.homeNavKeys
import com.aowen.predcompanion.feature.home.impl.di.homeModule
import com.aowen.predcompanion.feature.search.api.navigation.searchNavKeys
import com.aowen.predcompanion.feature.search.impl.di.searchModule
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.plus
import kotlinx.serialization.modules.subclass
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

@Serializable
internal data object AccountNavKey : NavKey

/** Everything the shared screens need. Grows as features are converted. */
val sharedModule = module {
    includes(homeModule, collectionsModule, buildsModule, searchModule)

    viewModelOf(::AppDataViewModel)
}

/** Keys the iOS screens can put on a back stack, including ones without a screen there yet. */
internal val sharedNavKeys: SerializersModule =
    homeNavKeys + collectionsNavKeys + searchNavKeys + buildsNavKeys +
        navKeySerializers { subclass(AccountNavKey.serializer()) }
