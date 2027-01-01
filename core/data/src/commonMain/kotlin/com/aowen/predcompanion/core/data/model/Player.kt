package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.model.data.toOneDecimalString
import com.aowen.predcompanion.core.data.helpers.ImageHelpers
import com.aowen.predcompanion.core.model.data.Player
import com.aowen.predcompanion.core.network.apollo.fragment.HeroFragment
import com.aowen.predcompanion.core.network.apollo.fragment.PlayerFragment
import com.aowen.predcompanion.core.network.apollo.type.Role

fun PlayerFragment.asPlayer(): Player {
    val gamesPlayed = generalStatistic?.result?.matchesPlayed ?: 0
    val gamesWon = generalStatistic?.result?.matchesWon ?: 0
    val latestRating = ratings.lastOrNull()?.playerRatingFragment
    return Player(
        id = id,
        name = name ?: "",
        winRate = winRateText(gamesWon, gamesPlayed),
        rankIconUrl = latestRating?.rank?.icon?.let {
            ImageHelpers.buildAssetsUrl(it)
        } ?: "",
        currentRankTitle = latestRating?.rank?.name ?: "",
        currentRankPoints = latestRating?.points?.toString() ?: "",
        favoriteRole = favRole?.toFavoriteRole() ?: "",
        favoriteHero = favoriteHeroFragment()?.asHeroDetails(),
        heroStatistics = heroStatistics?.asPlayerHeroStatistics() ?: emptyList()
    )
}


private fun Role.toFavoriteRole(): String = when (this) {
    Role.CARRY -> "Carry"
    Role.OFFLANE -> "Offlane"
    Role.MIDLANE -> "Midlane"
    Role.SUPPORT -> "Support"
    Role.JUNGLE -> "Jungle"
    Role.FILL -> "Fill"
    else -> ""
}

/**
 * The most played hero in the counted matches. The API's own favHero also counts bot matches
 * and takes no filter.
 */
internal fun PlayerFragment.favoriteHeroFragment(): HeroFragment? =
    heroStatistics?.results?.maxByOrNull { it.matchesPlayed }?.hero?.heroFragment

internal fun winRateText(won: Int, played: Int): String =
    if (played > 0) (won.toFloat() / played * 100).toOneDecimalString() + "%" else "-"