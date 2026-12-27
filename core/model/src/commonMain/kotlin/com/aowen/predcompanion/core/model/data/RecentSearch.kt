package com.aowen.predcompanion.core.model.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Something the user opened from search, as saved on the device. */
@Serializable
sealed interface RecentSearch {

    /** Identifies the entry; the same id can belong to two different kinds. */
    val key: String

    @Serializable
    @SerialName("player")
    data class Player(val details: PlayerInfo.PlayerDetails) : RecentSearch {
        override val key get() = "player:${details.playerId}"
    }

    @Serializable
    @SerialName("hero")
    data class Hero(val heroId: String) : RecentSearch {
        override val key get() = "hero:$heroId"
    }

    @Serializable
    @SerialName("item")
    data class Item(val itemName: String) : RecentSearch {
        override val key get() = "item:$itemName"
    }

    /** Builds aren't kept anywhere else on the device, so what the row shows is saved. */
    @Serializable
    @SerialName("build")
    data class Build(
        val buildId: String,
        val title: String,
        val author: String,
        val heroId: Long,
        val heroImageUrl: String? = null,
        val role: HeroRole? = null,
        val version: String? = null,
        val fiveStarScore: String = "0.0",
        val crestImage: String = "",
        val itemImages: List<String> = emptyList(),
    ) : RecentSearch {
        override val key get() = "build:$buildId"
    }
}
