package com.aowen.predcompanion.core.ui.model

import org.jetbrains.compose.resources.DrawableResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.bronze_200
import com.aowen.predcompanion.core.resources.diamond_200
import com.aowen.predcompanion.core.resources.gold_200
import com.aowen.predcompanion.core.resources.paragon_200
import com.aowen.predcompanion.core.resources.platinum_200
import com.aowen.predcompanion.core.resources.silver_200
import com.aowen.predcompanion.core.resources.unknown
import androidx.compose.ui.graphics.Color
import com.aowen.predcompanion.ui.theme.Bronze
import com.aowen.predcompanion.ui.theme.Diamond
import com.aowen.predcompanion.ui.theme.Gold
import com.aowen.predcompanion.ui.theme.LightKhaki
import com.aowen.predcompanion.ui.theme.Paragon
import com.aowen.predcompanion.ui.theme.Platinum
import com.aowen.predcompanion.ui.theme.Silver
import kotlinx.serialization.Serializable

@Serializable
enum class RankDetails(
    val rankText: String = "",
    val rankImageAssetId: DrawableResource,
    val rankColor: Color = LightKhaki
) {
    UNRANKED("Unranked", Res.drawable.unknown, LightKhaki),
    BRONZE_III("Bronze III", Res.drawable.bronze_200, Bronze),
    BRONZE_II("Bronze II", Res.drawable.bronze_200, Bronze),
    BRONZE_I("Bronze I", Res.drawable.bronze_200, Bronze),
    SILVER_III("Silver III", Res.drawable.silver_200, Silver),
    SILVER_II("Silver II", Res.drawable.silver_200, Silver),
    SILVER_I("Silver I", Res.drawable.silver_200, Silver),
    GOLD_III("Gold III", Res.drawable.gold_200, Gold),
    GOLD_II("Gold II", Res.drawable.gold_200, Gold),
    GOLD_I("Gold I", Res.drawable.gold_200, Gold),
    PLATINUM_III("Platinum III", Res.drawable.platinum_200, Platinum),
    PLATINUM_II("Platinum II", Res.drawable.platinum_200, Platinum),
    PLATINUM_I("Platinum I", Res.drawable.platinum_200, Platinum),
    DIAMOND_III("Diamond III", Res.drawable.diamond_200, Diamond),
    DIAMOND_II("Diamond II", Res.drawable.diamond_200, Diamond),
    DIAMOND_I("Diamond I", Res.drawable.diamond_200, Diamond),
    PARAGON("Paragon", Res.drawable.paragon_200, Paragon),
}

fun String.toRankColor(): Color =
    when {
        contains("Bronze") -> Bronze
        contains("Silver") -> Silver
        contains("Gold") -> Gold
        contains("Platinum") -> Platinum
        contains("Diamond") -> Diamond
        contains("Paragon") -> Paragon
        else -> LightKhaki
    }

fun Int?.toRankColor(): Color =
    when (this) {
        in 10..12 -> Bronze
        in 20..22 -> Silver
        in 30..32 -> Gold
        in 40..42 -> Platinum
        in 50..52 -> Diamond
        70 -> Paragon
        else -> LightKhaki
    }

fun Int?.toRankDetails(): RankDetails =
    when (this) {
        10 -> RankDetails.BRONZE_III
        11 -> RankDetails.BRONZE_II
        12 -> RankDetails.BRONZE_I
        20 -> RankDetails.SILVER_III
        21 -> RankDetails.SILVER_II
        22 -> RankDetails.SILVER_I
        30 -> RankDetails.GOLD_III
        31 -> RankDetails.GOLD_II
        32 -> RankDetails.GOLD_I
        40 -> RankDetails.PLATINUM_III
        41 -> RankDetails.PLATINUM_II
        42 -> RankDetails.PLATINUM_I
        50 -> RankDetails.DIAMOND_III
        51 -> RankDetails.DIAMOND_II
        52 -> RankDetails.DIAMOND_I
        70 -> RankDetails.PARAGON
        else -> RankDetails.UNRANKED
    }

fun Int?.toRankTitle(): String =
    when (this) {
        10 -> RankDetails.BRONZE_III.rankText
        11 -> RankDetails.BRONZE_II.rankText
        12 -> RankDetails.BRONZE_I.rankText
        20 -> RankDetails.SILVER_III.rankText
        21 -> RankDetails.SILVER_II.rankText
        22 -> RankDetails.SILVER_I.rankText
        30 -> "Gold III"
        31 -> "Gold II"
        32 -> "Gold I"
        40 -> "Platinum III"
        41 -> "Platinum II"
        42 -> "Platinum I"
        50 -> "Diamond III"
        51 -> "Diamond II"
        52 -> "Diamond I"
        70 -> "Paragon"
        else -> "Placement"
    }
