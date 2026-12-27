package com.aowen.predcompanion.feature.profile.impl.di

import com.aowen.predcompanion.core.ui.di.uiModule
import com.aowen.predcompanion.feature.profile.impl.ProfileViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val profileModule = module {
    includes(uiModule)

    viewModelOf(::ProfileViewModel)
}
