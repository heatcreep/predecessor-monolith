package com.aowen.predcompanion.core.ui.model

import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.DrawableResource

data class MatchListItemUiModel(
    val matchId: String,
    val playerId: String,
    val isWinner: Boolean,
    val gameModeStringRes: StringResource?,
    val isRanked: Boolean,
    val vpChange: VpChangeUiModel? = null,
    val timeSinceMatch: String,
    val heroImageUrl: String,
    val heroName: String,
    val heroId: String,
    val heroRoleDrawableId: DrawableResource?,
    val augmentImageSrc: String? = null,
    val eternalImageSrc: String? = null,
    val crest: ItemBoxUiModel? = null,
    val trinket: ItemBoxUiModel? = null,
    val items: List<ItemBoxUiModel?> = emptyList(),
    val performanceScore: String? = null,
    val minionsKilled: Int,
    /** Empty when the match duration is unknown. */
    val csPerMin: String,

    val kills: String,
    val deaths: String,
    val assists: String,
    val kdaValue: String,
) {
    data class ItemBoxUiModel(
        val id: String,
        val imageSrc: String
    )
}