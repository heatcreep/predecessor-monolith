package com.aowen.predcompanion.feature.search.impl

import com.aowen.predcompanion.core.model.data.HeroDetails
import com.aowen.predcompanion.core.model.data.ItemDetails
import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.core.model.data.RecentSearch
import com.aowen.predcompanion.core.ui.model.mapper.BuildUiListItem

/** A saved search with everything its row needs. */
sealed interface RecentSearchResult {
    val search: RecentSearch

    data class Player(override val search: RecentSearch.Player) : RecentSearchResult {
        val details: PlayerInfo.PlayerDetails get() = search.details
    }

    data class Hero(override val search: RecentSearch.Hero, val hero: HeroDetails) :
        RecentSearchResult

    data class Item(override val search: RecentSearch.Item, val item: ItemDetails) :
        RecentSearchResult

    data class Build(override val search: RecentSearch.Build, val build: BuildUiListItem) :
        RecentSearchResult
}
