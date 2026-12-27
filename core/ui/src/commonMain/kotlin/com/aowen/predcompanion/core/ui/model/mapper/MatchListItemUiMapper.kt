package com.aowen.predcompanion.core.ui.model.mapper

import com.aowen.predcompanion.core.model.data.MatchType
import com.aowen.predcompanion.core.ui.resources.stringRes
import com.aowen.predcompanion.core.ui.resources.drawableId
import com.aowen.predcompanion.core.data.model.getKda
import com.aowen.predcompanion.core.ui.model.helpers.toDecimalString
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.model.data.MatchDetails
import com.aowen.predcompanion.core.model.data.MatchHistoryItem
import com.aowen.predcompanion.core.ui.model.MatchListItemUiModel
import com.aowen.predcompanion.core.ui.model.VpChangeUiModel
import com.aowen.predcompanion.ui.utils.handleTimeSinceMatch

class MatchListItemUiMapper(
    private val heroRepository: HeroRepository,
) {

    val heroRoleMap = HeroRole.entries.associateBy { it.roleName }
    fun buildFrom(
        match: MatchDetails,
        playerId: String,
    ): MatchListItemUiModel? {
        val allPlayers = match.dusk.players + match.dawn.players
        val playerHero = allPlayers.firstOrNull { it.playerId == playerId } ?: return null
        val playerTeam = if (match.dusk.players.contains(playerHero)) "Dusk" else "Dawn"
        val isWinner = playerTeam == match.winningTeam

        return MatchListItemUiModel(
            matchId = match.matchId,
            playerId = playerHero.playerId,
            isWinner = isWinner,
            gameModeStringRes = null,
            isRanked = match.matchType == MatchType.RANKED,
            vpChange = playerHero.vpChange?.let {
                VpChangeUiModel(
                    amount = it
                )
            },
            timeSinceMatch = handleTimeSinceMatch(match.endTime),
            heroImageUrl = heroRepository.getHeroImageSrcById(playerHero.heroId),
            heroName = heroRepository.getHeroName(playerHero.heroId),
            heroId = playerHero.heroId,

            heroRoleDrawableId = heroRoleMap[playerHero.role?.lowercase()]?.drawableId,
            kills = playerHero.kills.toString(),
            deaths = playerHero.deaths.toString(),
            assists = playerHero.assists.toString(),
            kdaValue = playerHero.getKda(),
            minionsKilled = playerHero.minionsKilled,
            csPerMin = "",
        )
    }

    fun buildFrom(
        matchHistoryItem: MatchHistoryItem
    ): MatchListItemUiModel {
        val csPerMin = matchHistoryItem.csPerMin.toDouble().toDecimalString(1)
        return MatchListItemUiModel(
            matchId = matchHistoryItem.matchId,
            playerId = matchHistoryItem.playerId,
            isWinner = matchHistoryItem.isWinner,
            gameModeStringRes = matchHistoryItem.matchType.stringRes,
            isRanked = matchHistoryItem.isRanked,
            vpChange = matchHistoryItem.vpChange?.let {
                VpChangeUiModel(
                    amount = it
                )
            },
            timeSinceMatch = matchHistoryItem.timeSinceMatch,
            heroImageUrl = matchHistoryItem.heroImageSrc,
            heroName = matchHistoryItem.heroName,
            heroId = matchHistoryItem.heroId,
            augmentImageSrc = matchHistoryItem.augmentImageSrc,
            eternalImageSrc = matchHistoryItem.eternalImageSrc,
            crest = matchHistoryItem.crest?.let {
                MatchListItemUiModel.ItemBoxUiModel(
                    id = it.name,
                    imageSrc = it.imageSrc
                )
            },
            trinket = matchHistoryItem.trinket?.let {
                MatchListItemUiModel.ItemBoxUiModel(
                    id = it.name,
                    imageSrc = it.imageSrc
                )
            },
            items = matchHistoryItem.items.map {
                it?.let {
                    MatchListItemUiModel.ItemBoxUiModel(
                        id = it.name,
                        imageSrc = it.imageSrc
                    )
                }
            },
            heroRoleDrawableId = matchHistoryItem.heroRole?.drawableId,
            kills = matchHistoryItem.kills.toString(),
            deaths = matchHistoryItem.deaths.toString(),
            assists = matchHistoryItem.assists.toString(),
            minionsKilled = matchHistoryItem.minionsKilled,
            csPerMin = csPerMin,
            kdaValue = matchHistoryItem.kdaText,
        )
    }
}