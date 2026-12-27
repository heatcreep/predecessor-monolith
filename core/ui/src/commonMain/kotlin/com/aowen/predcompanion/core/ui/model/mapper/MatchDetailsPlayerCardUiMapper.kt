package com.aowen.predcompanion.core.ui.model.mapper

import com.aowen.predcompanion.core.ui.resources.drawableId
import com.aowen.predcompanion.core.data.model.getKda
import com.aowen.predcompanion.core.ui.model.helpers.toDecimalString
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.data.repository.items.ItemRepository
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.model.data.MatchDetails
import com.aowen.predcompanion.core.ui.model.HeroAndItemDetailsUiModel
import com.aowen.predcompanion.core.ui.model.MatchDetailsPlayerCardUiModel
import com.aowen.predcompanion.core.ui.model.PlayerPerkUiModel
import com.aowen.predcompanion.core.ui.model.PlayerStatsUiModel
import com.aowen.predcompanion.core.ui.model.VpChangeUiModel

class MatchDetailsPlayerCardUiMapper(
    private val heroRepository: HeroRepository,
    private val itemRepository: ItemRepository
) {

    val heroRoleMap = HeroRole.entries.associateBy { it.roleName }

    fun buildFrom(
        matchPlayerDetails: MatchDetails.MatchPlayerDetails
    ): MatchDetailsPlayerCardUiModel {
        val csPerMin = matchPlayerDetails.minionsKilledPerMin.toDouble().toDecimalString(1)
        val heroImageSrc = heroRepository.getHeroImageSrcById(matchPlayerDetails.heroId)
        val playerName = matchPlayerDetails.playerName
        val playerId = matchPlayerDetails.playerId
        return MatchDetailsPlayerCardUiModel(
            heroAndItemDetails = HeroAndItemDetailsUiModel(
                playerId = playerId,
                playerName = playerName,
                heroId = matchPlayerDetails.heroId,
                heroImageSrc = heroImageSrc,
                heroRoleDrawableId = heroRoleMap[matchPlayerDetails.role?.lowercase()]?.drawableId,
                vpChange = matchPlayerDetails.vpChange?.let { delta ->
                    VpChangeUiModel(
                        amount = delta
                    )
                },
                kills = matchPlayerDetails.kills.toString(),
                deaths = matchPlayerDetails.deaths.toString(),
                assists = matchPlayerDetails.assists.toString(),
                augment = matchPlayerDetails.augment?.toPlayerPerkUiModel(),
                eternal = matchPlayerDetails.eternal?.toPlayerPerkUiModel(),
                minorBlessing1 = matchPlayerDetails.minorBlessing1?.toPlayerPerkUiModel(),
                minorBlessing2 = matchPlayerDetails.minorBlessing2?.toPlayerPerkUiModel(),
                crest = matchPlayerDetails.crestId?.let { itemRepository.getItemById(it) }?.let {
                    HeroAndItemDetailsUiModel.ItemBoxUiModel(
                        it.imageSrc,
                        it.name
                    )
                },
                trinket = matchPlayerDetails.trinketId?.let { itemRepository.getItemById(it) }
                    ?.let {
                        HeroAndItemDetailsUiModel.ItemBoxUiModel(
                            it.imageSrc,
                            it.name
                        )
                    },
                items = matchPlayerDetails.itemIds.map {
                    itemRepository.getItemById(it)?.let { itemDetails ->
                        HeroAndItemDetailsUiModel.ItemBoxUiModel(
                            itemDetails.imageSrc,
                            itemDetails.name
                        )
                    }
                },
                kdaValue = matchPlayerDetails.getKda(),
                minionsKilled = matchPlayerDetails.minionsKilled,
                csPerMin = csPerMin,
            ),
            stats = PlayerStatsUiModel(
                heroImageSrc = heroImageSrc,
                playerName = playerName,
                kills = matchPlayerDetails.kills.toString(),
                deaths = matchPlayerDetails.deaths.toString(),
                assists = matchPlayerDetails.assists.toString(),
                minionsKilled = matchPlayerDetails.minionsKilled.toString(),
                minionsKilledPerMin = csPerMin,
                goldEarned = matchPlayerDetails.goldEarned.toString(),
                goldEarnedPerMin = matchPlayerDetails.goldEarnedPerMin.toDouble().toDecimalString(1),
                laneMinionsKilled = matchPlayerDetails.laneMinionsKilled.toString(),
                neutralMinionsKilled = matchPlayerDetails.neutralMinionsKilled.toString(),
                neutralMinionsTeamJungle = matchPlayerDetails.neutralMinionsTeamJungle.toString(),
                neutralMinionsEnemyJungle = matchPlayerDetails.neutralMinionsEnemyJungle.toString(),
                largestKillingSpree = matchPlayerDetails.largestKillingSpree.toString(),
                largestMultiKill = matchPlayerDetails.largestMultiKill.toString(),
                totalDamageDealt = matchPlayerDetails.totalDamageDealt.toString(),
                physicalDamageDealt = matchPlayerDetails.physicalDamageDealt.toString(),
                magicalDamageDealt = matchPlayerDetails.magicalDamageDealt.toString(),
                trueDamageDealt = matchPlayerDetails.trueDamageDealt.toString(),
                largestCriticalStrike = matchPlayerDetails.largestCriticalStrike.toString(),
                totalDamageDealtToHeroes = matchPlayerDetails.totalDamageDealtToHeroes.toString(),
                physicalDamageDealtToHeroes = matchPlayerDetails.physicalDamageDealtToHeroes.toString(),
                magicalDamageDealtToHeroes = matchPlayerDetails.magicalDamageDealtToHeroes.toString(),
                trueDamageDealtToHeroes = matchPlayerDetails.trueDamageDealtToHeroes.toString(),
                totalDamageDealtToStructures = matchPlayerDetails.totalDamageDealtToStructures.toString(),
                totalDamageDealtToObjectives = matchPlayerDetails.totalDamageDealtToObjectives.toString(),
                totalDamageTaken = matchPlayerDetails.totalDamageTaken.toString(),
                physicalDamageTaken = matchPlayerDetails.physicalDamageTaken.toString(),
                magicalDamageTaken = matchPlayerDetails.magicalDamageTaken.toString(),
                trueDamageTaken = matchPlayerDetails.trueDamageTaken.toString(),
                totalDamageTakenFromHeroes = matchPlayerDetails.totalDamageTakenFromHeroes.toString(),
                physicalDamageTakenFromHeroes = matchPlayerDetails.physicalDamageTakenFromHeroes.toString(),
                magicalDamageTakenFromHeroes = matchPlayerDetails.magicalDamageTakenFromHeroes.toString(),
                trueDamageTakenFromHeroes = matchPlayerDetails.trueDamageTakenFromHeroes.toString(),
            )
        )
    }

    private fun MatchDetails.Perk.toPlayerPerkUiModel(): PlayerPerkUiModel {
        return PlayerPerkUiModel(
            iconUrl = this.iconUrl,
            name = this.name,
            description = this.description,
        )
    }
}
