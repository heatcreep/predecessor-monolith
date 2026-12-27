package com.aowen.predcompanion.di

import com.aowen.predcompanion.feature.builds.impl.di.buildsModule
import com.aowen.predcompanion.feature.collections.impl.di.collectionsModule
import com.aowen.predcompanion.feature.profile.impl.di.profileModule
import com.aowen.predcompanion.feature.search.impl.di.searchModule
import com.aowen.predcompanion.shared.sharedModule
import org.koin.dsl.module

val appModule = module {
    includes(buildsModule, collectionsModule, profileModule, searchModule, sharedModule)
}
