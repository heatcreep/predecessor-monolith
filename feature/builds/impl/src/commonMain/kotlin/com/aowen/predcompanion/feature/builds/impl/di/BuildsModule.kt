package com.aowen.predcompanion.feature.builds.impl.di

import com.aowen.predcompanion.core.ui.di.uiModule
import com.aowen.predcompanion.feature.builds.BuildsScreenViewModel
import com.aowen.predcompanion.feature.builds.builddetails.BuildDetailsScreenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val buildsModule = module {
    includes(uiModule)

    viewModelOf(::BuildsScreenViewModel)
    viewModel { (buildId: String) -> BuildDetailsScreenViewModel(buildId, get(), get(), get()) }
}
