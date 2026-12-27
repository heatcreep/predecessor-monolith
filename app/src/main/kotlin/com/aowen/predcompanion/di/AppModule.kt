package com.aowen.predcompanion.di

import com.aowen.predcompanion.MainActivityViewModel
import com.aowen.predcompanion.feature.builds.impl.di.buildsModule
import com.aowen.predcompanion.feature.collections.impl.di.collectionsModule
import com.aowen.predcompanion.feature.home.impl.di.homeModule
import com.aowen.predcompanion.feature.profile.impl.di.profileModule
import com.aowen.predcompanion.feature.search.impl.di.searchModule
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    includes(buildsModule, collectionsModule, homeModule, profileModule, searchModule)

    viewModelOf(::MainActivityViewModel)
}
