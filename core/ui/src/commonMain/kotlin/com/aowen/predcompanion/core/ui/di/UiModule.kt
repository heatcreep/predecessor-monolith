package com.aowen.predcompanion.core.ui.di

import com.aowen.predcompanion.core.data.di.dataModule
import com.aowen.predcompanion.core.ui.model.mapper.BuildListItemUiMapper
import com.aowen.predcompanion.core.ui.model.mapper.MatchDetailsPlayerCardUiMapper
import com.aowen.predcompanion.core.ui.model.mapper.MatchListItemUiMapper
import com.aowen.predcompanion.core.ui.model.mapper.PlayerProfileUiMapper
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val uiModule = module {
    includes(dataModule)

    factoryOf(::BuildListItemUiMapper)
    factoryOf(::MatchDetailsPlayerCardUiMapper)
    factoryOf(::MatchListItemUiMapper)
    factoryOf(::PlayerProfileUiMapper)
}
