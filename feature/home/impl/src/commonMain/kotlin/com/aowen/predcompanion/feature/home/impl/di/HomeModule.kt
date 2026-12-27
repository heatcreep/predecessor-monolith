package com.aowen.predcompanion.feature.home.impl.di

import com.aowen.predcompanion.core.ui.di.uiModule
import com.aowen.predcompanion.feature.home.impl.HomeScreenViewModel
import com.aowen.predcompanion.feature.home.impl.matches.matchdetails.MatchDetailsViewModel
import com.aowen.predcompanion.feature.home.impl.matches.model.mapper.MatchDetailsUiMapper
import com.aowen.predcompanion.feature.home.impl.matches.model.mapper.MatchPlayerCardUiModelMapper
import com.aowen.predcompanion.feature.home.impl.playerdetails.PlayerDetailsViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homeModule = module {
    includes(uiModule)

    factoryOf(::MatchDetailsUiMapper)
    factoryOf(::MatchPlayerCardUiModelMapper)
    viewModelOf(::HomeScreenViewModel)
    viewModel { (matchId: String) -> MatchDetailsViewModel(matchId, get(), get()) }
    viewModel { (playerId: String) -> PlayerDetailsViewModel(playerId, get(), get(), get()) }
}
