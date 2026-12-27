package com.aowen.predcompanion.feature.search.impl.di

import com.aowen.predcompanion.core.ui.di.uiModule
import com.aowen.predcompanion.feature.search.impl.SearchScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val searchModule = module {
    includes(uiModule)

    viewModelOf(::SearchScreenViewModel)
}
