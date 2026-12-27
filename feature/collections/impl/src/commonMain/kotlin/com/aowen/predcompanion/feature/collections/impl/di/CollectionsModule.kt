package com.aowen.predcompanion.feature.collections.impl.di

import com.aowen.predcompanion.core.ui.di.uiModule
import com.aowen.predcompanion.feature.collections.impl.CollectionsScreenViewModel
import com.aowen.predcompanion.feature.collections.impl.eternals.EternalDetailsViewModel
import com.aowen.predcompanion.feature.collections.impl.herodetails.HeroDetailsViewModel
import com.aowen.predcompanion.feature.collections.impl.itemdetails.ItemDetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val collectionsModule = module {
    includes(uiModule)

    viewModelOf(::CollectionsScreenViewModel)
    viewModel { (heroId: String) -> HeroDetailsViewModel(heroId, get(), get(), get(), get()) }
    viewModel { (itemName: String) -> ItemDetailsViewModel(itemName, get()) }
    viewModel { (eternalId: String) -> EternalDetailsViewModel(eternalId, get()) }
}
