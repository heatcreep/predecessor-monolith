package com.aowen.predcompanion.core.data.model

import com.aowen.predcompanion.core.data.helpers.ImageHelpers
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.model.data.InventoryItem
import com.aowen.predcompanion.core.model.data.MatchHistoryItem
import com.aowen.predcompanion.core.model.data.MatchType
import com.aowen.predcompanion.core.network.apollo.fragment.MatchResultsFragment
import com.aowen.predcompanion.core.network.apollo.type.GameMode
import com.aowen.predcompanion.core.network.apollo.type.PerkSlot
import com.aowen.predcompanion.core.network.apollo.type.Role
import com.aowen.predcompanion.core.network.apollo.type.SlotType
import kotlin.math.roundToLong
import kotlin.time.Clock
import kotlin.time.Instant


fun MatchResultsFragment.Result.asMatchHistoryItem(): MatchHistoryItem {
    val isWinner = this.team == this.match.winningTeam
    val isRanked = this.match.gameMode == GameMode.RANKED
    val newPoints = rating?.newPoints
    val points = rating?.points
    val augmentImageSrc =
        this.perkData?.firstOrNull { it?.slot == PerkSlot.HERO_SPECIFIC_1 }?.icon?.let {
            ImageHelpers.buildAssetsUrl(it)
        }
    val eternalImageSrc = this.perkData?.firstOrNull { it?.slot == PerkSlot.ETERNAL_1 }?.icon?.let {
        ImageHelpers.buildAssetsUrl(it)
    }
    val crest =
        inventoryItemData?.firstOrNull { it?.itemDataFragment?.item?.data?.slotType == SlotType.CREST }
            ?.let {
                InventoryItem.Crest(
                    name = it.itemDataFragment.item.name,
                    imageSrc = ImageHelpers.buildAssetsUrl(it.itemDataFragment.item.data?.icon ?: "")
                )
            }
    val trinket =
        inventoryItemData?.firstOrNull { it?.itemDataFragment?.item?.data?.slotType == SlotType.TRINKET }
            ?.let {
                InventoryItem.Trinket(
                    name = it.itemDataFragment.item.name,
                    imageSrc = ImageHelpers.buildAssetsUrl(it.itemDataFragment.item.data?.icon ?: "")
                )
            }
    val items =
        List(6) { index ->
            inventoryItemData?.filter { it?.itemDataFragment?.item?.data?.slotType == SlotType.PASSIVE }
                ?.getOrNull(index)?.let {
                    InventoryItem.Passive(
                        name = it.itemDataFragment.item.name,
                        imageSrc = ImageHelpers.buildAssetsUrl(it.itemDataFragment.item.data?.icon ?: "")
                    )
                }
        }

    return MatchHistoryItem(
        matchId = this.match.id,
        playerId = this.player.id,
        isWinner = isWinner,
        matchType = this.match.gameMode.asMatchType(),
        isRanked = isRanked,
        vpChange = if (newPoints != null && points != null) {
            (newPoints - points).roundToLong()
        } else null,
        augmentImageSrc = augmentImageSrc,
        eternalImageSrc = eternalImageSrc,
        crest = crest,
        trinket = trinket,
        items = items,
        matchDurationInMinutes = minutesBetween(this.match.startTime, this.match.endTime),
        minionsKilled = this.minionsKilled,
        timeSinceMatch = handleTimeSinceMatch(this.match.endTime),
        heroImageSrc = this.heroData?.icon?.let { ImageHelpers.buildAssetsUrl(it) } ?: "",
        heroName = this.heroData?.displayName ?: "",
        heroId = this.heroData?.hero?.id ?: "",
        heroRole = this.role.asHeroRole(),
        kills = this.kills,
        deaths = this.deaths,
        assists = this.assists,
        kdaText = this.getKda()
    )
}

fun GameMode.asMatchType(): MatchType = when (this) {
    GameMode.RANKED -> MatchType.RANKED
    GameMode.ARAM -> MatchType.ARAM
    GameMode.DAYBREAK -> MatchType.DAYBREAK
    GameMode.PRACTICE -> MatchType.PRACTICE
    else -> MatchType.UNRANKED
}

private fun Role?.asHeroRole(): HeroRole? = when (this) {
    Role.CARRY -> HeroRole.Carry
    Role.OFFLANE -> HeroRole.Offlane
    Role.MIDLANE -> HeroRole.Midlane
    Role.SUPPORT -> HeroRole.Support
    Role.JUNGLE -> HeroRole.Jungle
    else -> null
}

private fun MatchResultsFragment.Result.getKda(): String {
    val deaths = if (this.deaths == 0) 1 else this.deaths
    val kda = (this.kills.toFloat() + this.assists.toFloat()) / deaths.toFloat()
    return if (kda.isNaN()) 0.0.toString() else kda.toDecimal("#.##")
}

private fun minutesBetween(start: Instant, end: Instant): Int {
    val duration = end - start
    return duration.inWholeMinutes.toInt()
}

private fun handleTimeSinceMatch(endTime: Instant): String {
    val duration = Clock.System.now() - endTime

    return when {
        duration.inWholeDays > 1 -> "${duration.inWholeDays} days ago"
        duration.inWholeDays.toInt() == 1 -> "1 day ago"
        duration.inWholeHours >= 2 -> "${duration.inWholeHours}hrs ago"
        duration.inWholeHours.toInt() == 1 -> "1h ago"
        duration.inWholeMinutes >= 2 -> "${duration.inWholeMinutes} mins ago"
        duration.inWholeMinutes.toInt() == 1 -> "1 min ago"
        duration.inWholeSeconds in 5..59 -> "${duration.inWholeSeconds} sec ago"
        else -> "Just now"
    }
}